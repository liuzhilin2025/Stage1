package com.practice.review.p8;

public class number {

    public static int sumDigits(int n) {
        if (n < 10) {
            return n;
        }
            return (n % 10) + sumDigits(n / 10);

        }


    public static void main(String[] args) {
        System.out.println("123的各位数字之和是：" + sumDigits(123));
        System.out.println("9999的数字之和是：" + sumDigits(9999));
        System.out.println("128的数字之和是：" + sumDigits(128));
    }
}







//题目：给定一个正整数，计算它的各位数字之和。
        // 要求：
        //必须使用递归实现（不能用 while 循环）。
        // 方法签名：public static int sumDigits(int n)。
        //例子：
        // sumDigits(123) -> 1+2+3 = 6
        // sumDigits(9999) -> 36
// 必须有一个明确的终止条件（n < 10 时直接返回 n）。