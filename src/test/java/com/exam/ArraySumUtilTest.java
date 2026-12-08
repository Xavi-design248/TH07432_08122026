package com.exam;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArraySumUtilTest {
    private final ArraySumUtil util = new ArraySumUtil();

    @Test
    public void testValidPartition() {
        int[] arr = {10, 50, 200};
        assertEquals(260, util.sumInRange(arr));
    }

    @Test
    public void testLowerBoundary() {
        int[] arr = {0, 1, 2};
        assertEquals(3, util.sumInRange(arr));
    }

    @Test
    public void testUpperBoundary() {
        int[] arr = {999, 1000, 1001};
        assertEquals(1999, util.sumInRange(arr));
    }

    @Test
    public void testInvalidPartition_OutOfRange() {
        int[] arr = {-50, 0, 1005, 5000};
        assertEquals(0, util.sumInRange(arr));
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        assertEquals(0, util.sumInRange(arr));
    }

    @Test
    public void testNullArray() {
        assertThrows(IllegalArgumentException.class, () -> util.sumInRange(null));
    }
}
