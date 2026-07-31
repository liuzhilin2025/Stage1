package com.practice.week3.T;

public class ArrayUtil {
    public static <T> void printArray(T[] array) {
        for (T t : array) {
            System.out.println(t + " ");
        }
    }

    public static void main(String[] args) {
        String[] array1 = {"hello", "world", "java"};
        Integer[] array2 = {1, 2, 3, 4, 5, 6};
        ArrayUtil.printArray(array1);
        System.out.println();
        ArrayUtil.printArray(array2);

    }
}
