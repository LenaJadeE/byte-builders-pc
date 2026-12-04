# ByteBuilders PC

A Java console point-of-sale app for a custom PC shop. A customer builds an order one item at a time, sees every item and the total at checkout, and gets a receipt file for each order.

## Main Features

- **Home screen:** 1) New Order, 0) Exit
- **Order screen:** 1) Add PC, 2) Add Support Plan, 3) Add Setup Visit, 4) Checkout, 0) Cancel Order. The order so far is listed above the menu, newest at the bottom.
- **Build your own PC:** pick one type and one size, then add parts and accessories one at a time. A part asks "Extra?" once, for a second one. An accessory keeps asking "Extra?", so the customer can buy as many as they want, like three monitors.
- **Free choices:** standard parts, software extras, care items and a pre-installed OS.
- **Signature PCs:** pick the Gaming Beast or the Office Starter by name, then add or remove parts and accessories before it goes on the order. The price follows the parts.
- **Checkout:** shows every item with all its choices, each price, and the order total. An empty order shows a friendly message instead. Confirm saves a receipt and goes back to Home. Cancel throws the order away.
- **Receipts:** one new file per confirmed order in `receipts/`, named by the date and time, like `20261203-143005.txt`. The app creates the folder if it is missing.
- **Input checking:** a letter, a blank or a number that isn't on the menu asks again, so bad input never crashes the app.

## Screen Map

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
           └── runCheckout()    empty order           → message, back to Order screen
                                1) Confirm            → saves the receipt, back to Home
                                0) Cancel             → back to Home
```

- **addPC():** build your own, Gaming Beast or Office Starter. Build your own asks type, size, parts (Extra? once), accessories (Extra? until you say no), standard parts, software extras, care items, then pre-installed OS. A signature PC lets you add a part, add an accessory, or remove one.
- **addSupportPlan():** size (Plus, Pro Plus, Elite Plus), then your preferred kind of support communication (phone, chat, email).
- **addSetupVisit():** kind (home visit $99.99, office visit $149.99).
- **runCheckout():** the empty-order rule, then the details and total, then 1) Confirm or 0) Cancel.

## User Stories
**Title:** Add PC

As a customer, I want to build a PC one step at a time, so that I get exactly the parts I want and see the price.

- [ ] I can pick one size (Basic, Standard or Pro) and one type from numbered lists
- [ ] I can add parts and accessories, and each one asks "Extra?" (another one, full price again). I can buy as many of an accessory as I want, like three monitors
- [ ] Standard parts, software extras, care items and the pre-installed OS are free
- [ ] A letter, a blank or a number that isn't on the list asks me again
- [ ] The finished PC goes on my order with the right price

---

**Title:** Checkout

As a customer, I want to see everything on my order and the total before I confirm, so that I can check it's correct.

- [ ] Every item is listed with its parts, its price, and the order total, in the order I added them
- [ ] An order with no PC, support plan or setup visit shows a friendly message and returns to the Order screen
- [ ] 1 Confirm saves the receipt and goes back to Home
- [ ] 0 Cancel throws the order away and goes back to Home
- [ ] Prices show two decimal places, like $919.98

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

Parts are priced by the PC's size: RAM, SSD, graphics card, CPU, liquid cooling, Wi-Fi card.

| Accessory | Price | Each extra |
|---|---|---|
| keyboard | $49.99 | $49.99 |
| mouse | $29.99 | $29.99 |
| monitor | $199.99 | $199.99 |
| webcam | $69.99 | $69.99 |
| switch board | $39.99 | $39.99 |

Accessories cost the same for every size, like in a real store.

**Extra** means another one of the same part or accessory, so it costs the full price again. A part can have one extra. An accessory can have as many extras as the customer wants, and each one is listed under Extra accessories (for example, `Extra accessories: monitor, monitor`).

- **Types (included):** desktop tower, mini PC, gaming rig, workstation
- **Free:** standard parts, software extras, care items, pre-installed OS
- **Support plan:** $5.00 Plus, $10.00 Pro Plus, $20.00 Elite Plus (phone, chat or email support)
- **Setup visit:** $99.99 home visit, $149.99 office visit (an office visit costs more because it usually means setting up a network and more than one machine)

### Price Checks

| What's ordered | How it adds up | Price |
|---|---|---|
| Basic PC, RAM and an extra RAM, a monitor and an extra monitor | 500 + 10 + 10 + 199.99 + 199.99 | $919.98 |
| The same at Standard | 800 + 20 + 20 + 199.99 + 199.99 | $1239.98 |
| The same at Pro | 1200 + 40 + 40 + 199.99 + 199.99 | $1679.98 |
| Basic PC with only free choices | 500 | $500.00 |
| Basic PC with three monitors | 500 + 199.99 × 3 | $1099.97 |
| A Pro Plus support plan and a home visit | 10 + 99.99 | $109.99 |
| An order: the $919.98 PC, an Elite Plus support plan and a setup visit | 919.98 + 20 + 99.99 | $1039.97 |

These are checked by the JUnit tests in `PriceCheckTest` and `OrderTest`.

### Signature PCs

| PC | What's on it | How it adds up | Price |
|---|---|---|---|
| Gaming Beast | Pro gaming rig: RAM, graphics card, CPU, liquid cooling, keyboard, mouse, monitor | 1200 + 4 × 40 + 49.99 + 29.99 + 199.99 | $1639.97 |
| Office Starter | Basic desktop tower: RAM, SSD, keyboard, mouse, office suite, antivirus, pre-installed OS | 500 + 2 × 10 + 49.99 + 29.99 | $599.98 |

The customer can add or remove parts and accessories before the PC goes on the order, one at a time. Removing the RAM from the Gaming Beast drops it from $1639.97 to $1599.97.

## Diagram
![byteBuildersDiagram.png](byteBuildersDiagram.png)

## Interesting Code

`PC.getPrice()` starts with the base price for the size. Every part costs the same for that size, so it counts the parts and multiplies once. Accessories each have their own price, so it adds them one at a time, including every extra:

```java
@Override
public BigDecimal getPrice() {
    int pricedParts = parts.size() + extraParts.size();
    BigDecimal total = Menu.getBasePrice(size).add(getPartPrice().multiply(new BigDecimal(pricedParts)));

    for (String accessory : accessories) {
        total = total.add(Menu.getAccessoryPrice(accessory));
    }

    for (String accessory : extraAccessories) {
        total = total.add(Menu.getAccessoryPrice(accessory));
    }

    return total;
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

That's polymorphism: the list holds `OrderItem`, but Java runs the version for a PC, a support plan or a setup visit.

## Screenshots

### Home Screen
![homeScreen.png](homeScreen.png)

### Order Screen
![orderScreen.png](orderScreen.png)

### Add PC Screen
![addPCScreen.png](addPCScreen.png)

### Checkout Screen
![checkoutScreen.png](checkoutScreen.png)

## Project Structure

```text
byte-builders-pc
├── pom.xml
├── README.md
├── byteBuildersDiagram.png
├── byteBuildersDiagram.excalidraw
├── homeScreen.png
├── orderScreen.png
├── addPCScreen.png
├── checkoutScreen.png
├── receipts
│   └── .gitkeep
└── src
    ├── main/java/com/pluralsight/bytebuilders
    │   ├── App.java
    │   ├── model
    │   │   ├── Menu.java
    │   │   ├── OrderItem.java
    │   │   ├── PC.java
    │   │   ├── GamingBeast.java
    │   │   ├── OfficeStarter.java
    │   │   ├── SupportPlan.java
    │   │   ├── SetupVisit.java
    │   │   └── Order.java
    │   ├── data
    │   │   └── ReceiptWriter.java
    │   └── ui
    │       ├── Console.java
    │       └── UserInterface.java
    └── test/java/com/pluralsight/bytebuilders/model
        ├── PriceCheckTest.java
        └── OrderTest.java
```

## How to Run

1. Clone the repository and open it in IntelliJ IDEA (Java 17).
2. Run `App` in `com.pluralsight.bytebuilders`.
3. Receipts are saved in the `receipts` folder, next to `pom.xml`. The folder is kept in Git with a `.gitkeep` file, and the app creates it if it is ever missing.
4. To check the prices, right-click the `test` folder and choose **Run 'All Tests'**.
