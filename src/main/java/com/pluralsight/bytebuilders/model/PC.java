package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PC extends OrderItem {
    private final String size;
    private final String type;
    private boolean preinstalledOS;
    private final List<String> parts;
    private final List<String> extraParts;
    private final List<String> accessories;
    private final List<String> extraAccessories;
    private final List<String> standardParts;
    private final List<String> softwareExtras;
    private final List<String> careItems;

    public PC(String size, String type) {
        super(size + " " + type);
        this.size = size;
        this.type = type;
        this.preinstalledOS = false;
        this.parts = new ArrayList<>();
        this.extraParts = new ArrayList<>();
        this.accessories = new ArrayList<>();
        this.extraAccessories = new ArrayList<>();
        this.standardParts = new ArrayList<>();
        this.softwareExtras = new ArrayList<>();
        this.careItems = new ArrayList<>();
    }

    public List<String> getParts() {
        return parts;
    }

    public List<String> getAccessories() {
        return accessories;
    }

    public void setPreinstalledOS(boolean preinstalledOS) {
        this.preinstalledOS = preinstalledOS;
    }

    public void addPart(String part, boolean extra) {
        parts.add(part);
        if (extra) {
            extraParts.add(part);
        }
    }

    public void addAccessory(String accessory) {
        accessories.add(accessory);
    }

    public void addExtraAccessory(String accessory) {
        extraAccessories.add(accessory);
    }

    public void removePart(String part) {
        if (extraParts.contains(part)) {
            extraParts.remove(part);
        } else {
            parts.remove(part);
        }
    }

    public void removeAccessory(String accessory) {
        if (extraAccessories.contains(accessory)) {
            extraAccessories.remove(accessory);
        } else {
            accessories.remove(accessory);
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
        int pricedParts = parts.size() + extraParts.size();
        BigDecimal total = Menu.getBasePrice(size).add(getPartPrice().multiply(new BigDecimal(pricedParts)));

        for (String accessory : accessories) {
            total = total.add(Menu.getAccessoryPrice(accessory));
        }

        for (String accessory : extraAccessories) {
            total = total.add(Menu.getAccessoryPrice(accessory));
        }

        return total;
    }

    @Override
    public String getDescription() {
        String description = size + " " + type;
        description += "\nPre-installed OS: " + (preinstalledOS ? "yes" : "no");
        description += describeList("Parts", parts);
        description += describeList("Extra parts", extraParts);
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
