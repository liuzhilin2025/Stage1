package com.practice.week3.IntegerSafeManager;

public class IntegerUtil {
    public static int parseIntSafely(String str) {
        if (str == null || str.isEmpty()) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println(parseIntSafely("123"));
        System.out.println(parseIntSafely("abc"));
        System.out.println(parseIntSafely(""));
        System.out.println(parseIntSafely(null));
        System.out.println(parseIntSafely("9999999999"));
    }
}
