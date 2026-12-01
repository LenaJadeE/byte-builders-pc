package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PC extends OrderItem {
    private String size;
    private String type;
    private boolean preinstalledOS;
    private List<String> upgrades;
    private List<String> extraUpgrades;
    private List<String> accessories;
    private List<String> extraAccessories;
    private List<String> standardParts;
    private List<String> softwareExtras;
    private List<String> careItems;

    public PC(String size, String type) {
        super(size + " " + type);
        this.size = size;
        this.type = type;
        this.preinstalledOS = false;
        this.upgrades = new ArrayList<>();
        this.extraUpgrades = new ArrayList<>();
        this.accessories = new ArrayList<>();
        this.extraAccessories = new ArrayList<>();
        this.standardParts = new ArrayList<>();
        this.softwareExtras = new ArrayList<>();
        this.careItems = new ArrayList<>();
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
