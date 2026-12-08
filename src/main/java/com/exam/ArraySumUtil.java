package com.exam;

public class ArraySumUtil {
    public int sumInRange(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Mang khong duoc null");
        }
        int sum = 0;
        for (int num : arr) {
            if (num >= 1 && num <= 1000) {
                sum += num;
            }
        }
        return sum;
    }
}
