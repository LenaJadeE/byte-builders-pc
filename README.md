## Screen map
```
main
 └── runHomeScreen()         1) New Order         → runOrderScreen()
      │                      0) Exit
      │
      └── runOrderScreen()   1) Add PC            → addPC()
                             2) Add Support Plan  → addSupportPlan()
                             3) Add Setup Visit   → addSetupVisit()
                             4) Checkout          → checkout()
                             0) Cancel Order      → back to Home
```

## Diagram
![projectDiagram.png](projectDiagram.png)
