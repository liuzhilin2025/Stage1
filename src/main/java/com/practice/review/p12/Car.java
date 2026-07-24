package com.practice.review.p12;

public class Car implements Payable{

    protected String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double calculateFee(long hours) {
        return hours * 5;
    }
}
















// 题目：模拟一个停车场收费系统。
//1. 定义一个接口 Payable，包含方法 double calculateFee(long hours)。
//2. 创建三个类实现该接口：
//◦ Car：每小时收费 5 元。
//◦ SUV：每小时收费 8 元。
//◦ Motorcycle：每小时收费 2 元。
//3. 在 main 中：
//◦ 创建这三个类型的对象，存入 ArrayList<Payable>。
//◦ 遍历列表，用多态方式计算停车 3 小时的费用并打印