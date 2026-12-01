package com.pluralsight.bytebuilders.model;

import java.math.BigDecimal;
import java.util.List;

public final class Menu {
    private Menu() { }

    public static final String SHOP_NAME = "ByteBuilders PC";

    public static final List<String> SUPPORT_SIZES = List.of("Small", "Medium", "Large");
    public static final List<String> SUPPORT_KINDS = List.of("phone support", "chat support", "email support");
    public static final List<String> SETUP_VISIT_KINDS = List.of("home visit", "office visit");

    private static final List<BigDecimal> SUPPORT_PRICES = List.of(new BigDecimal("5.00"), new BigDecimal("10.00"), new BigDecimal("20.00"));
    private static final BigDecimal SETUP_VISIT_PRICE = new BigDecimal("50.00");

    public static BigDecimal getSupportPrice(String size) {
        return SUPPORT_PRICES.get(SUPPORT_SIZES.indexOf(size));
    }

    public static BigDecimal getSetupVisitPrice() {
        return SETUP_VISIT_PRICE;
    }

}
