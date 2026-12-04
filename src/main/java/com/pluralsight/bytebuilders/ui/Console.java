package com.pluralsight.bytebuilders.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Console {
    private final Scanner scanner;

    public Console() {
        this.scanner = new Scanner(System.in);
    }

    public int promptForInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("That isn't a number.");
            }

            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    public boolean promptForYesNo(String message) {
        while (true) {
            System.out.print(message + " (y/n): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("y")) {
                return true;
            }
            if (input.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Please enter y or n.");
        }
    }

    public int chooseIndex(String title, List<String> choices) {
        System.out.println();
        System.out.println(title);
        printChoices(choices);

        int number = promptForInt("Your choice (1-" + choices.size() + "): ", 1, choices.size());
        return number - 1;
    }

    public String chooseOne(String title, List<String> choices) {
        return choices.get(chooseIndex(title, choices));
    }

    public int chooseIndexOrDone(String title, List<String> choices) {
        System.out.println();
        System.out.println(title + " (0 when you're done)");
        printChoices(choices);

        int number = promptForInt("Your choice (0-" + choices.size() + "): ", 0, choices.size());
        return number - 1;
    }

    public String chooseOneOrDone(String title, List<String> choices) {
        int index = chooseIndexOrDone(title, choices);

        if (index == -1) {
            return null;
        }
        return choices.get(index);
    }

    public List<String> chooseMany(String title, List<String> choices) {
        List<String> chosen = new ArrayList<>();
        String choice = chooseOneOrDone(title, choices);

        while (choice != null) {
            chosen.add(choice);
            choice = chooseOneOrDone(title, choices);
        }

        return chosen;
    }

    private void printChoices(List<String> choices) {
        for (int i = 0; i < choices.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + choices.get(i));
        }
    }
}
