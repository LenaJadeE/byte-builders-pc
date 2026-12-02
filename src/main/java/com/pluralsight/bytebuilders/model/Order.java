package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items;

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
        boolean hasPC = false;
        boolean hasSupportPlanOrSetupVisit = false;

        for (OrderItem item : items) {
            if (item instanceof PC) {
                hasPC = true;
            } else if (item instanceof SupportPlan || item instanceof SetupVisit) {
                hasSupportPlanOrSetupVisit = true;
            }
        }

        return hasPC || hasSupportPlanOrSetupVisit;
    }

    public String getDetails() {
        String details = "";
        int number = 1;

        for (OrderItem item : items) {
            details += number + ". " + item.getName() + " - " + Menu.formatMoney(item.getPrice()) + "\n";

            for (String line : item.getDescription().split("\n")) {
                details += "     " + line + "\n";
            }

            number++;
        }

        details += "\nTotal: " + Menu.formatMoney(getTotal()) + "\n";
        return details;
    }
}
