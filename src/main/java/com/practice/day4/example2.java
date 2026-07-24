package com.practice.day4;

public class example2 {
    public static void main(String[] args) {
        for (int i = 2; i <= 9; i += 2) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j + "x" + i + "=" + (i * j) + "\t");
            }

            System.out.println();
        }
    }
}
