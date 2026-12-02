package com.pluralsight.bytebuilders.ui;

import com.pluralsight.bytebuilders.data.ReceiptWriter;
import com.pluralsight.bytebuilders.model.Menu;
import com.pluralsight.bytebuilders.model.Order;
import com.pluralsight.bytebuilders.model.OrderItem;
import com.pluralsight.bytebuilders.model.SupportPlan;

import java.util.ArrayList;
import java.util.List;

public class UserInterface {
    private Console console;
    private ReceiptWriter receiptWriter;

    public UserInterface() {
        this.console = new Console();
        this.receiptWriter = new ReceiptWriter();
    }

    public void runHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== " + Menu.SHOP_NAME + " ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = console.promptForInt("Choose an option: ", 0, 1);

            if (choice == 1) {
                runOrderScreen();
            } else {
                running = false;
            }
        }
        System.out.println("Thanks for visiting " + Menu.SHOP_NAME + ". Goodbye!");
    }

    private void runOrderScreen() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            displayOrderSoFar(order);

            System.out.println("1) Add PC");
            System.out.println("2) Add Support Plan");
            System.out.println("3) Add Setup Visit");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = console.promptForInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    addPC(order);
                    break;
                case 2:
                    addSupportPlan(order);
                    break;
                case 3:
                    addSetupVisit(order);
                    break;
                case 4:
                    runCheckout(order);
                    break;
                case 0:
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
            }
        }
    }

    private void displayOrderSoFar(Order order) {
        System.out.println();
        System.out.println("--- Your order ---");

        if (order.getItems().isEmpty()) {
            System.out.println("(nothing yet)");
        }

        for (OrderItem item : order.getItems()) {
            System.out.println(item.getName() + " - " + Menu.formatMoney(item.getPrice()));
        }

        System.out.println();
    }

    private void addSetupVisit(Order order) {
        List<String> sizeChoices = new ArrayList<>();

        for (String size : Menu.SUPPORT_SIZES) {
            sizeChoices.add(size + " - " + Menu.formatMoney(Menu.getSupportPrice(size)));
        }

        String sizeChoice = console.chooseOne("Pick a support plan size:", sizeChoices);
        String size = Menu.SUPPORT_SIZES.get(sizeChoices.indexOf(sizeChoice));
        String kind = console.chooseOne("Pick the kind of support:", Menu.SUPPORT_KINDS);

        SupportPlan supportPlan = new SupportPlan(size, kind);
        order.addItem(supportPlan);
        System.out.println("Added: " + supportPlan.getName() + " (" + supportPlan.getDescription() + ")");
    }

    private void addSupportPlan(Order order) {
        
    }

    private void addPC(Order order) {
    }

    private void runCheckout(Order order) {
    }

}