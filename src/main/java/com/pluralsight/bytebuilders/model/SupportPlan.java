package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;

public class SupportPlan extends OrderItem {
    private final String size;
    private final String kind;

    public SupportPlan(String size, String kind) {
        super("Support plan");
        this.size = size;
        this.kind = kind;
    }

    @Override
    public BigDecimal getPrice() {
        return Menu.getSupportPrice(size);
    }

    @Override
    public String getDescription() {
        return size + ", " + kind;
    }
}
