package com.pluralsight.bytebuilders.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void getTotal_should_return60_forMediumSupportPlanAndHomeVisit() {
        Order order = new Order();
        order.addItem(new SupportPlan("Medium", "chat support"));
        order.addItem(new SetupVisit("home visit"));
        BigDecimal expected = new BigDecimal("60.00");

        BigDecimal actual = order.getTotal();

        assertEquals(0, expected.compareTo(actual));
    }
}