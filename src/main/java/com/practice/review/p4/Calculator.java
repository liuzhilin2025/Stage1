package com.practice.review.p4;

public interface Calculator {
    int compute(int a, int b);
}








// 题目：定义一个接口 Calculator，里面有一个抽象方法 int compute(int a, int b)。
//要求：
//1. 创建两个类 Addition 和 Multiplication，分别实现这个接口，compute 方法分别返回 a+b 和 a*b。
//2. 在 main 方法中，创建一个 ArrayList<Calculator>，将 Addition 和 Multiplication 的对象放进去。
//3. 遍历这个列表，对 (10, 20) 进行计算并打印结果。
//期望输出：
//Addition result: 30
//Multiplication result: 200