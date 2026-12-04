package com.pluralsight.bytebuilders.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PriceCheckTest {

    private PC createPriceCheckPC(String size) {
        PC pc = new PC(size, "desktop tower");
        pc.addPart("RAM", true);
        pc.addAccessory("monitor", true);
        return pc;
    }

    @Test
    void getPrice_should_return540_forBasicPriceCheck() {
        PC pc = createPriceCheckPC("Basic");
        BigDecimal expected = new BigDecimal("540.00");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return880_forStandardPriceCheck() {
        PC pc = createPriceCheckPC("Standard");
        BigDecimal expected = new BigDecimal("880.00");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return1360_forProPriceCheck() {
        PC pc = createPriceCheckPC("Pro");
        BigDecimal expected = new BigDecimal("1360.00");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return20_forElitePlusSupportPlan() {
        SupportPlan supportPlan = new SupportPlan("Elite Plus", "chat support");
        BigDecimal expected = new BigDecimal("20.00");

        BigDecimal actual = supportPlan.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return50_forSetupVisit() {
        SetupVisit setupVisit = new SetupVisit("home visit");
        BigDecimal expected = new BigDecimal("50.00");

        BigDecimal actual = setupVisit.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_notChange_forFreeParts() {
        PC pc = new PC("Basic", "mini PC");
        pc.addStandardPart("case fans");
        pc.addSoftwareExtra("web browser");
        pc.addCareItem("cleaning kit");
        pc.setPreinstalledOS(true);
        BigDecimal expected = new BigDecimal("500.00");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getTotal_should_addEveryItem() {
        Order order = new Order();
        order.addItem(createPriceCheckPC("Basic"));
        order.addItem(new SupportPlan("Elite Plus", "chat support"));
        order.addItem(new SetupVisit("home visit"));
        BigDecimal expected = new BigDecimal("610.00");

        BigDecimal actual = order.getTotal();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void canCheckout_should_returnFalse_forEmptyOrder() {
        Order order = new Order();

        boolean actual = order.canCheckout();

        assertFalse(actual);
    }

    @Test
    void canCheckout_should_returnTrue_forSupportPlanOnly() {
        Order order = new Order();
        order.addItem(new SupportPlan("Plus", "phone support"));

        boolean actual = order.canCheckout();

        assertTrue(actual);
    }
}
