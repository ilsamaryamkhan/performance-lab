package com.lab.performance;

import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testCalculateTotal() {
        long result = App.calculateTotal(Arrays.asList(10, 20, 30));
        assertEquals(60, result);
    }

    @Test
    public void testEmptyOrders() {
        long result = App.calculateTotal(Collections.emptyList());
        assertEquals(0, result);
    }

    @Test
    public void testDuplicateOrders() {
        long result = App.calculateTotal(Arrays.asList(10, 10, 20));
        assertEquals(40, result);
    }

    @Test
    public void testLargeOrders() {
        List<Integer> orders = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            orders.add(i);
        }
        long result = App.calculateTotal(orders);
        assertEquals(5000050000L, result);
    }
}
