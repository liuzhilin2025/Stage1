package com.practice.day2;

public class example2 {
    public static void main(String[] args){
        int a = 5;
        int b = 2;

        int result1 = a / b;
        System.out.println("5 / 2的结果(int除法）：" + result1);

        double result2 = a / (double)b;
        System.out.println("5 / 2的结果(浮点除法)：" + result2);
    }
}
