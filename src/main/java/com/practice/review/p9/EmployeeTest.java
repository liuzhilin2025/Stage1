package com.practice.review.p9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeTest {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "张三", 5000));
        employees.add(new Employee(2, "李四", 12000));
        employees.add(new Employee(3, "王五", 9000));
        employees.add(new Employee(4, "赵六", 20000));
        employees.add(new Employee(5, "秦七", 3000));
        employees.add(new Employee(6, "李老八", 7000));

        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.getSalary(), e1.getSalary());
            }
        });
        for (Employee e : employees) {
            if (e.salary > 8000) {
                System.out.println(e);
            }
        }
    }
}


// 题目：设计一个 Employee 类，包含 int id、String name、double salary。
// 要求：
// 1. 在 main 中创建一个 ArrayList<Employee>，至少添加 5 个员工（ID 从 1 开始自增）。
// 2. 实现以下功能（写在同一个类的 main 方法里）：
// 按工资降序排序并打印（使用匿名内部类 Comparator）。
// 过滤出工资大于 8000 的员工，放入新的列表并打印（手动遍历，不用 Stream）。
// 计算所有员工的平均工资，打印结果。