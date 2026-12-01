package com.pluralsight.model;

import java.math.BigDecimal;

public abstract class OrderItem {
    private String name;

    public OrderItem(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public abstract BigDecimal getPrice();

    public abstract String getDescription();

}
