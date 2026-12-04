package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class Order {
    private final List<OrderItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }

    public boolean canCheckout() {
        return !items.isEmpty();
    }

    public String getDetails() {
        List<String> lines = new ArrayList<>();
        int number = 1;

        for (OrderItem item : items) {
            lines.add(number + ". " + item.getName() + " - " + Menu.formatMoney(item.getPrice()));

            for (String line : item.getDescription().split("\n")) {
                lines.add("     " + line);
            }

            number++;
        }

        lines.add("");
        lines.add("Total: " + Menu.formatMoney(getTotal()));
        return String.join("\n", lines) + "\n";
    }
}
