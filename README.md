**Title:** Add PC

As a customer, I want to build a PC one step at a time, so that I get exactly the parts I want and see the price.

- [ ] I can pick one size (Basic, Standard or Pro) and one type from numbered lists
- [ ] I can add upgrades and accessories, and each one asks "Extra?" (a second one, full price again)
- [ ] Standard parts, software extras and care items are free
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


## Diagram
![projectDiagram.png](projectDiagram.png)
