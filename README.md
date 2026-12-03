# ByteBuilders PC

A Java console point-of-sale app for a custom PC shop. A customer builds an order one item at a time, sees every item and the total at checkout, and gets a receipt file for each order.

## Main Features

- **Home screen:** 1) New Order, 0) Exit
- **Order screen:** 1) Add PC, 2) Add Support Plan, 3) Add Setup Visit, 4) Checkout, 0) Cancel Order. The order so far is listed above the menu, newest at the bottom.
- **Build your own PC:** pick one type and one size, then add parts and accessories one at a time. Each one asks "Extra?", which means a second one at the full price again.
- **Free choices:** standard parts, software extras, care items and a pre-installed OS.
- **Signature PCs:** pick the Gaming Beast or the Office Starter by name, then add or remove parts and accessories before it goes on the order. The price follows the parts.
- **Checkout:** shows every item with all its choices, each price, and the order total. Confirm saves a receipt and goes back to Home. Cancel throws the order away.
- **Receipts:** one new file per confirmed order in `receipts/`, named by the date and time, like `20261202-122635.txt`.
- **Input checking:** a letter, a blank or a number that isn't on the menu asks again, so bad input never crashes the app.

## Screen map
```text
main
 └── runHomeScreen()            1) New Order          → runOrderScreen()
      │                         0) Exit
      │
      └── runOrderScreen()      1) Add PC             → addPC()
           │                    2) Add Support Plan   → addSupportPlan()
           │                    3) Add Setup Visit    → addSetupVisit()
           │                    4) Checkout           → runCheckout()
           │                    0) Cancel Order       → back to Home
           │
           ├── addPC()          1) Build your own     → buildPC()
           │                    2) Gaming Beast       → customizeSignaturePC()
           │                    3) Office Starter     → customizeSignaturePC()
           │
           ├── customizeSignaturePC()
           │                    1) Add a part         → addOnePart()
           │                    2) Add an accessory   → addOneAccessory()
           │                    3) Remove a part or accessory → removePartOrAccessory()
           │                    0) Done               → the PC goes on the order
           │
           └── runCheckout()    1) Confirm            → saves the receipt, back to Home
                                0) Cancel             → back to Home
```
- **addPC():** build your own, Gaming Beast or Office Starter. Build your own asks type, size, parts (Extra?), accessories (Extra?), standard parts, software extras, care items, then pre-installed OS. A signature PC lets you add a part, add an accessory, or remove one.
- **addSupportPlan():** size (Small, Medium, Large), then kind (phone, chat, email).
- **addSetupVisit():** kind (home visit, office visit).
- **runCheckout():** the empty-order rule, then the details and total, then 1) Confirm or 0) Cancel.

**Title:** Add PC

As a customer, I want to build a PC one step at a time, so that I get exactly the parts I want and see the price.

- [ ] I can pick one size (Basic, Standard or Pro) and one type from numbered lists
- [ ] I can add parts and accessories, and each one asks "Extra?" (a second one, full price again)
- [ ] Standard parts, software extras care items and the pre-installed OS are free
- [ ] If I say no to the pre-installed OS, the software extras question is skipped
- [ ] A letter, a blank or a number that isn't on the list asks me again
- [ ] The finished PC goes on my order with the right price

---

**Title:** Checkout

As a customer, I want to see everything on my order and the total before I confirm, so that I can check it's correct.

- [ ] Every item is listed with its parts, its price, and the order total, in the order I added them
- [ ] An order with no PC, support plan or setup visit shows a friendly message and returns to the Order screen
- [ ] 1 Confirm saves the receipt and goes back to Home
- [ ] 0 Cancel throws the order away and goes back to Home
- [ ] Prices show two decimal places, like $540.00

---

**Title:** Receipt File

As a customer, I want a saved receipt for my order, so that I have a record of what I bought and paid.

- [ ] Confirming creates one new file in the receipts folder for that order
- [ ] The file is named by the date and time, like 20261201-143005.txt
- [ ] The file has the same items, parts and total I saw at Checkout
- [ ] Two orders make two files, and Cancel makes none

## Prices

|  | Basic | Standard | Pro |
|---|---|---|---|
| PC (base price) | $500.00 | $800.00 | $1200.00 |
| Part | $10.00 | $20.00 | $40.00 |
| Extra part | $10.00 | $20.00 | $40.00 |
| Accessory | $10.00 | $20.00 | $40.00 |
| Extra accessory | $10.00 | $20.00 | $40.00 |

**Extra** means a second one of the same part or accessory, so it costs the full price again.

- **Types (included):** desktop tower, mini PC, gaming rig, workstation
- **Parts:** RAM, SSD, graphics card, CPU, liquid cooling, Wi-Fi card
- **Accessories:** keyboard, mouse, monitor, webcam, switch board
- **Free:** standard parts, software extras, care items, pre-installed OS
- **Support plan:** $5.00 Plus, $10.00 Pro Plus, $20.00 Elite Plus (phone, chat or email support)
- **Setup visit:** $50.00 (home visit or office visit)

### Price Checks

| What's ordered | How it adds up | Price |
|---|---|---|
| Basic PC, a part and an extra part, an accessory and an extra accessory | 500 + 10 + 10 + 10 + 10 | $540.00 |
| The same at Standard | 800 + 20 + 20 + 20 + 20 | $880.00 |
| The same at Pro | 1200 + 40 + 40 + 40 + 40 | $1360.00 |
| Basic PC with only free choices | 500 | $500.00 |
| An order: the $540.00 PC, a Large support plan and a setup visit | 540 + 20 + 50 | $610.00 |

These are checked by the JUnit tests in `PriceCheckTest` and `OrderTest`.

### Signature PCs

| PC | What's on it | How it adds up | Price |
|---|---|---|---|
| Gaming Beast | Pro gaming rig: RAM, graphics card, CPU, liquid cooling, keyboard, mouse, monitor | 1200 + 7 × 40 | $1480.00 |
| Office Starter | Basic desktop tower: RAM, SSD, keyboard, mouse, office suite, antivirus, pre-installed OS | 500 + 4 × 10 | $540.00 |


## Diagram
![projectDiagram.png](projectDiagram.png)

## Interesting Code

`PC.getPrice()` works out the price from the size. Every part, accessory and extra costs the same amount for that size, so it counts them and multiplies once:

```java
@Override
public BigDecimal getPrice() {
    int pricedParts = parts.size() + extraParts.size() + accessories.size() + extraAccessories.size();
    BigDecimal partsTotal = getPartPrice().multiply(new BigDecimal(pricedParts));
    return Menu.getBasePrice(size).add(partsTotal);
}
```

`Order.getTotal()` never needs to know what kind of item it's adding. Each item runs its own `getPrice()`:

```java
public BigDecimal getTotal() {
    BigDecimal total = BigDecimal.ZERO;

    for (OrderItem item : items) {
        total = total.add(item.getPrice());
    }

    return total;
}
```
