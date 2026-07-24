package com.practice.review.p9;

public class Employee {
    protected int id;
    protected String name;
    protected double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}










// 题目：设计一个 Employee 类，包含 int id、String name、double salary。
// 要求：
// 1. 在 main 中创建一个 ArrayList<Employee>，至少添加 5 个员工（ID 从 1 开始自增）。
// 2. 实现以下功能（写在同一个类的 main 方法里）：
// 按工资降序排序并打印（使用匿名内部类 Comparator）。
// 过滤出工资大于 8000 的员工，放入新的列表并打印（手动遍历，不用 Stream）。
// 计算所有员工的平均工资，打印结果。