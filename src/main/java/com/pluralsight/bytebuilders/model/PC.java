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

    public void setPreinstalledOS(boolean preinstalledOS) {
        this.preinstalledOS = preinstalledOS;
    }

    public void addUpgrade(String upgrade, boolean extra) {
        upgrades.add(upgrade);
        if (extra) {
            extraUpgrades.add(upgrade);
        }
    }

    public void addAccessory(String accessory, boolean extra) {
        accessories.add(accessory);
        if (extra) {
            extraAccessories.add(accessory);
        }
    }

    public void addStandardPart(String part) {
        standardParts.add(part);
    }

    public void addSoftwareExtra(String software) {
        softwareExtras.add(software);
    }

    public void addCareItem(String careItem) {
        careItems.add(careItem);
    }

    public BigDecimal getPartPrice() {
        return Menu.getPartPrice(size);
    }

    @Override
    public BigDecimal getPrice() {
        int pricedParts = upgrades.size() + extraUpgrades.size() + accessories.size() + extraAccessories.size();
        BigDecimal partsTotal = getPartPrice().multiply(new BigDecimal(pricedParts));
        return Menu.getBasePrice(size).add(partsTotal);
    }

    @Override
    public String getDescription() {
        String description = "Pre-installed OS: " + (preinstalledOS ? "yes" : "no");
        description += describeList("Upgrades", upgrades);
        description += describeList("Extra upgrades", extraUpgrades);
        description += describeList("Accessories", accessories);
        description += describeList("Extra accessories", extraAccessories);
        description += describeList("Standard parts", standardParts);
        description += describeList("Software extras", softwareExtras);
        description += describeList("Care items", careItems);
        return description;
    }

    private String describeList(String label, List<String> items) {
        if (items.isEmpty()) {
            return "";
        }
        return "\n" + label + ": " + String.join(", ", items);
    }
}
