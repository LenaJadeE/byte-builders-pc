package com.pluralsight.model;

import java.math.BigDecimal;

public class SupportPlan extends OrderItem {
    private String size;
    private String kind;

    public SupportPlan(String size, String kind) {
        super("Support plan");
        this.size = size;
        this.kind = kind;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getKind() { return kind; }
    public void setKind(String kind) { this.kind = kind; }

    @Override
    public BigDecimal getPrice() {
        return Menu.SUPPORT_PRICES.get(Menu.SUPPORT_SIZES.indexOf(size));
    }

    @Override
    public String getDescription() {
        return size + ", " + kind;
    }
}