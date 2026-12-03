package com.pluralsight.bytebuilders.ui;

import com.pluralsight.bytebuilders.data.ReceiptWriter;
import com.pluralsight.bytebuilders.model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserInterface {
    private final Console console;
    private final ReceiptWriter receiptWriter;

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
                    if (runCheckout(order)) {
                        ordering = false;
                    }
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

    private void addSupportPlan(Order order) {
        List<String> sizeChoices = new ArrayList<>();

        for (String size : Menu.SUPPORT_SIZES) {
            sizeChoices.add(size + " - " + Menu.formatMoney(Menu.getSupportPrice(size)));
        }

        int sizeIndex = console.chooseIndex("Select your support plan size:", sizeChoices);
        String size = Menu.SUPPORT_SIZES.get(sizeIndex);
        String kind = console.chooseOne("Select the kind of support:", Menu.SUPPORT_KINDS);

        SupportPlan supportPlan = new SupportPlan(size, kind);
        order.addItem(supportPlan);
        System.out.println("Added: " + supportPlan.getName() + " (" + supportPlan.getDescription() + ")");
    }

    private void addSetupVisit(Order order) {
        String title = "Select the kind of setup visit (" + Menu.formatMoney(Menu.getSetupVisitPrice()) + "):";
        String kind = console.chooseOne(title, Menu.SETUP_VISIT_KINDS);

        SetupVisit setupVisit = new SetupVisit(kind);
        order.addItem(setupVisit);
        System.out.println("Added: " + setupVisit.getName() + " (" + kind + ")");
    }

    private void addPC(Order order) {
        GamingBeast gamingBeast = new GamingBeast();
        OfficeStarter officeStarter = new OfficeStarter();

        List<String> pcChoices = new ArrayList<>();
        pcChoices.add("Build your own");
        pcChoices.add(gamingBeast.getName() + " - " + Menu.formatMoney(gamingBeast.getPrice()));
        pcChoices.add(officeStarter.getName() + " - " + Menu.formatMoney(officeStarter.getPrice()));

        int pcIndex = console.chooseIndex("=== Add PC ===", pcChoices);
        PC pc;

        if (pcIndex == 1) {
            pc = gamingBeast;
            customizeSignaturePC(pc);
        } else if (pcIndex == 2) {
            pc = officeStarter;
            customizeSignaturePC(pc);
        } else {
            pc = buildPC();
        }

        order.addItem(pc);
        System.out.println("Added: " + pc.getName() + " - " + Menu.formatMoney(pc.getPrice()));
    }

    private PC buildPC() {
        String type = console.chooseOne("Select your PC type:", Menu.TYPES);

        List<String> sizeChoices = new ArrayList<>();

        for (String size : Menu.SIZES) {
            sizeChoices.add(size + " - " + Menu.formatMoney(Menu.getBasePrice(size)));
        }

        int sizeIndex = console.chooseIndex("Select your PC size:", sizeChoices);
        PC pc = new PC(Menu.SIZES.get(sizeIndex), type);

        addParts(pc);
        addAccessories(pc);

        for (String standardPart : console.chooseMany("Add a standard part (free)", Menu.STANDARD_PARTS)) {
            pc.addStandardPart(standardPart);
        }
        for (String softwareExtra : console.chooseMany("Add a software extra (free)", Menu.SOFTWARE_EXTRAS)) {
            pc.addSoftwareExtra(softwareExtra);
        }
        for (String careItem : console.chooseMany("Add a care item (free)", Menu.CARE_ITEMS)) {
            pc.addCareItem(careItem);
        }

        pc.setPreinstalledOS(console.promptForYesNo("Would you like a pre-installed OS (free)?"));
        return pc;
    }

    private void addParts(PC pc) {
        String title = "Add a part (" + Menu.formatMoney(pc.getPartPrice()) + " each)";
        String part = console.chooseOneOrDone(title, Menu.PARTS);

        while (part != null) {
            pc.addPart(part, askForExtra(pc, part));
            part = console.chooseOneOrDone(title, Menu.PARTS);
        }
    }

    private void addAccessories(PC pc) {
        String title = "Add an accessory (" + Menu.formatMoney(pc.getPartPrice()) + " each)";
        String accessory = console.chooseOneOrDone(title, Menu.ACCESSORIES);

        while (accessory != null) {
            pc.addAccessory(accessory, askForExtra(pc, accessory));
            accessory = console.chooseOneOrDone(title, Menu.ACCESSORIES);
        }
    }

    private boolean askForExtra(PC pc, String item) {
        String price = Menu.formatMoney(pc.getPartPrice());
        return console.promptForYesNo("Extra? Add a second " + item + " for " + price + " more");
    }

    private void customizeSignaturePC(PC pc) { boolean customizing = true;

        while (customizing) {
            System.out.println();
            System.out.println(pc.getName() + " - " + Menu.formatMoney(pc.getPrice()));
            System.out.println(pc.getDescription());
            System.out.println();
            System.out.println("1) Add a part");
            System.out.println("2) Add an accessory");
            System.out.println("3) Remove a part or accessory");
            System.out.println("0) Done");

            int choice = console.promptForInt("Your choice (0-3): ", 0, 3);

            switch (choice) {
                case 1:
                    addOnePart(pc);
                    break;
                case 2:
                    addOneAccessory(pc);
                    break;
                case 3:
                    removePartOrAccessory(pc);
                    break;
                case 0:
                    customizing = false;
                    break;
            }
        }
    }

    private void addOnePart(PC pc) {
        String part = console.chooseOne("Add which part?", Menu.PARTS);

        if (pc.getParts().contains(part)) {
            System.out.println(part + " is already on this PC.");
            return;
        }

        pc.addPart(part, askForExtra(pc, part));
    }

    private void addOneAccessory(PC pc) {
        String accessory = console.chooseOne("Add which accessory?", Menu.ACCESSORIES);

        if (pc.getAccessories().contains(accessory)) {
            System.out.println(accessory + " is already on this PC.");
            return;
        }

        pc.addAccessory(accessory, askForExtra(pc, accessory));
    }

    private void removePartOrAccessory(PC pc) {
        List<String> removable = new ArrayList<>(pc.getParts());
        removable.addAll(pc.getAccessories());

        if (removable.isEmpty()) {
            System.out.println("There is nothing to remove.");
            return;
        }

        String item = console.chooseOne("Remove which one?", removable);

        if (pc.getParts().contains(item)) {
            pc.removePart(item);
        } else {
            pc.removeAccessory(item);
        }

        System.out.println(item + " was removed.");
    }

    private boolean runCheckout(Order order) {
        if (!order.canCheckout()) {
            System.out.println("Your order is empty. Add a PC, a support plan or a setup visit first.");
            return false;
        }

        System.out.println();
        System.out.println("=== Checkout ===");
        System.out.print(order.getDetails());
        System.out.println();
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");

        int choice = console.promptForInt("Your choice (0-1): ", 0, 1);

        if (choice == 0) {
            System.out.println("Order cancelled.");
            return true;
        }

        try {
            String fileName = receiptWriter.saveReceipt(order);
            System.out.println("Thank you! Your receipt was saved to " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("Sorry, the receipt could not be saved. Please try again.");
            return false;
        }
    }
}