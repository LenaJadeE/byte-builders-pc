package com.pluralsight.bytebuilders.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void getTotal_should_return109_99_forProPlusSupportPlanAndHomeVisit() {
        Order order = new Order();
        order.addItem(new SupportPlan("Pro Plus", "chat support"));
        order.addItem(new SetupVisit("home visit"));
        BigDecimal expected = new BigDecimal("109.99");

        BigDecimal actual = order.getTotal();

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void getTotal_should_returnZero_forEmptyOrder() {
        Order order = new Order();
        BigDecimal expected = BigDecimal.ZERO;

        BigDecimal actual = order.getTotal();

        assertEquals(0, expected.compareTo(actual));
    }
}