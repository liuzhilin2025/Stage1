package com.practice.review.basic.p2;

public class ArrayUtils {
    // 核心泛型方法
    public static <T> T getMiddle(T... elements) {
        // 判空保护（如果没传参数，直接返回null）
        if (elements == null || elements.length == 0) {
            return null;
        }
        // 中间索引算法：长度 / 2
        int middleIndex = (elements.length - 1) / 2;
        return elements[middleIndex];
    }

    public static void main(String[] args) {
        // 1. 测试1：奇数个元素
        System.out.println(getMiddle("A", "B", "C", "D", "E"));
        // 输出C

        // 2. 测试2：偶数个元素（返回靠前的）
        System.out.println(getMiddle(1, 2, 3, 4));
        // 输出2

        Integer i = getMiddle(1,3,5,7);
        System.out.println(i);

        // 3. 测试3：只有2个元素
        System.out.println(getMiddle("Hello", "World"));
        // 输出Hello

        // 4. 测试4：不同类型混用？不推荐，但Java会推断成共同父类（Object）
        // 实际开发中一般保持类型一致
    }

}









// 题目：编写一个泛型工具类 ArrayUtils，包含一个静态泛型方法 public static <T> T getMiddle(T... elements)。
//要求：
//1. 该方法接收可变参数，返回数组中间的元素。
//◦ 如果数组长度为奇数，返回正中间的那个。
//◦ 如果数组长度为偶数，返回中间两个中靠前的那一个（比如 [1,2,3,4] 返回 2）。
//2. 在 main 中测试：
//◦ 传入 "A", "B", "C", "D", "E" → 打印 "C"。
//◦ 传入 1, 2, 3, 4 → 打印 2。
//◦ 传入 "Hello", "World" → 打印 "Hello"。