package com.practice.review.basic.p8;


public class TestPair {
    public static void main(String[] args) {
        // 创建 Pair<String, Integer>
        Pair<String, Integer> original = new Pair<>("age", 25);
        System.out.println("原始对象: " + original);
        System.out.println("key = " + original.getKey() + ", value = " + original.getValue());

        // 调用 reverse()，得到 Pair<Integer, String>
        Pair<Integer, String> reversed = original.reverse();
        System.out.println("反转后对象: " + reversed);
        System.out.println("key = " + reversed.getKey() + ", value = " + reversed.getValue());

        // 验证原始对象未被修改
        System.out.println("原始对象未改变: " + original);
    }
}