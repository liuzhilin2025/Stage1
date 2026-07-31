package com.practice.week3.FilterTest;

public class Employee {
    private String name;
    private String department;
    private double salary;
    private int age;

    public Employee(String name, String department, double salary, int age) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                '}';
    }
}




// 要求：
//1. 创建 Employee 类，包含 String name、String department（部门）、double salary（薪资）、int age（年龄）。
//2. 定义接口 Filter，包含方法 boolean test(Employee e)。
//3. 在 main 中创建一个 ArrayList<Employee>，添加 5 个员工（部门、薪资、年龄随意）。
//4. 用匿名内部类分别创建以下筛选器：
//◦ salaryFilter：筛选薪资大于 5000 的员工。
//◦ ageFilter：筛选年龄在 25 到 35 之间的员工（包含边界值）。
//◦ departmentFilter：筛选指定部门的员工（比如“技术部”）。
//5. 分别测试三个筛选器，打印筛选结果。
//6. （进阶）：创建一个 CompositeFilter，接收一个 Filter 列表，同时应用所有条件（即同时满足薪资 > 5000 且年龄在 25 到 35 之间）。