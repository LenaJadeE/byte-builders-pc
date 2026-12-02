package com.pluralsight.bytebuilders.ui;

import com.pluralsight.bytebuilders.data.ReceiptWriter;
import com.pluralsight.bytebuilders.model.Menu;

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
    }

    private void runOrderScreen() {

    }
}