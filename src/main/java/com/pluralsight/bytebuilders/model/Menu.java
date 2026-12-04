package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.List;

public final class Menu {
    public static final String SHOP_NAME = "ByteBuilders PC";

    public static final List<String> SIZES = List.of("Basic", "Standard", "Pro");
    public static final List<String> TYPES = List.of("desktop tower", "mini PC", "gaming rig", "workstation");
    public static final List<String> PARTS = List.of("RAM", "SSD", "graphics card", "CPU", "liquid cooling", "Wi-Fi card");
    public static final List<String> ACCESSORIES = List.of("keyboard", "mouse", "monitor", "webcam", "switch board");
    public static final List<String> STANDARD_PARTS = List.of("case fans", "RGB lighting", "glass side panel", "dust filters", "cable management kit", "thermal paste", "power cable", "motherboard standoffs", "driver USB stick");
    public static final List<String> SOFTWARE_EXTRAS = List.of("antivirus trial", "web browser", "office suite trial", "media player", "backup tool", "ai interface");
    public static final List<String> CARE_ITEMS = List.of("carrying bag", "cleaning kit");

    public static final List<String> SUPPORT_SIZES = List.of("Plus", "Pro Plus", "Elite Plus");
    public static final List<String> SUPPORT_KINDS = List.of("phone support", "chat support", "email support");

    public static final List<String> SETUP_VISIT_KINDS = List.of("home visit", "office visit");

    private static final List<BigDecimal> BASE_PRICES = List.of(new BigDecimal("500.00"), new BigDecimal("800.00"), new BigDecimal("1200.00"));
    private static final List<BigDecimal> PART_PRICES = List.of(new BigDecimal("10.00"), new BigDecimal("20.00"), new BigDecimal("40.00"));
    private static final List<BigDecimal> SUPPORT_PRICES = List.of(new BigDecimal("5.00"), new BigDecimal("10.00"), new BigDecimal("20.00"));
    private static final List<BigDecimal> ACCESSORY_PRICES = List.of(new BigDecimal("49.99"), new BigDecimal("29.99"), new BigDecimal("199.99"), new BigDecimal("69.99"), new BigDecimal("39.99"));
    private static final List<BigDecimal> SETUP_VISIT_PRICES = List.of(new BigDecimal("99.99"), new BigDecimal("149.99"));

    public static BigDecimal getSupportPrice(String size) {
        return SUPPORT_PRICES.get(SUPPORT_SIZES.indexOf(size));
    }

    public static BigDecimal getSetupVisitPrice(String kind) {
        return SETUP_VISIT_PRICES.get(SETUP_VISIT_KINDS.indexOf(kind));
    }

    public static BigDecimal getBasePrice(String size) {
        return BASE_PRICES.get(SIZES.indexOf(size));
    }

    public static BigDecimal getPartPrice(String size) {
        return PART_PRICES.get(SIZES.indexOf(size));
    }

    public static BigDecimal getAccessoryPrice(String accessory) {
        return ACCESSORY_PRICES.get(ACCESSORIES.indexOf(accessory));
    }

    public static String formatMoney(BigDecimal amount) {
        return String.format("$%.2f", amount);
    }
}
