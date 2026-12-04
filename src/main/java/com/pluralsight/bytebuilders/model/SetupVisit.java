package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;

public class SetupVisit extends OrderItem {
    private final String kind;

    public SetupVisit(String kind) {
        super("On-site setup visit");
        this.kind = kind;
    }

    @Override
    public BigDecimal getPrice() {
        return Menu.getSetupVisitPrice(kind);
    }

    @Override
    public String getDescription() {
        return kind;
    }
}