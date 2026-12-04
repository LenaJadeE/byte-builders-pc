package com.pluralsight.bytebuilders.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PriceCheckTest {

    private PC createPriceCheckPC(String size) {
        PC pc = new PC(size, "desktop tower");
        pc.addPart("RAM", true);
        pc.addAccessory("monitor");
        pc.addExtraAccessory("monitor");
        return pc;
    }

    @Test
    void getPrice_should_return919_98_forBasicPriceCheck() {
        PC pc = createPriceCheckPC("Basic");
        BigDecimal expected = new BigDecimal("919.98");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return1239_98_forStandardPriceCheck() {
        PC pc = createPriceCheckPC("Standard");
        BigDecimal expected = new BigDecimal("1239.98");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return1679_98_forProPriceCheck() {
        PC pc = createPriceCheckPC("Pro");
        BigDecimal expected = new BigDecimal("1679.98");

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
    void getPrice_should_return99_99_forHomeVisit() {
        SetupVisit setupVisit = new SetupVisit("home visit");
        BigDecimal expected = new BigDecimal("99.99");

        BigDecimal actual = setupVisit.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getPrice_should_return149_99_forOfficeVisit() {
        SetupVisit setupVisit = new SetupVisit("office visit");
        BigDecimal expected = new BigDecimal("149.99");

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
        BigDecimal expected = new BigDecimal("1039.97");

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

    @Test
    void getDescription_should_listEachExtraMonitor() {
        PC pc = new PC("Basic", "desktop tower");
        pc.addAccessory("monitor");
        pc.addExtraAccessory("monitor");
        pc.addExtraAccessory("monitor");

        String actual = pc.getDescription();

        assertTrue(actual.contains("Extra accessories: monitor, monitor"));
    }

    @Test
    void getPrice_should_addEveryMonitor_forThreeMonitors() {
        PC pc = new PC("Basic", "desktop tower");
        pc.addAccessory("monitor");
        pc.addExtraAccessory("monitor");
        pc.addExtraAccessory("monitor");
        BigDecimal expected = new BigDecimal("1099.97");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void removeAccessory_should_removeOneMonitorAtATime() {
        PC pc = new PC("Basic", "desktop tower");
        pc.addAccessory("monitor");
        pc.addExtraAccessory("monitor");
        pc.addExtraAccessory("monitor");
        pc.removeAccessory("monitor");
        BigDecimal expected = new BigDecimal("899.98");

        BigDecimal actual = pc.getPrice();

        assertEquals(0, expected.compareTo(actual));
    }
}
