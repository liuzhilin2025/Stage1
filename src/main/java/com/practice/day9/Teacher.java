package com.practice.day9;

/**
 * 子类：老师
 * 继承 Person，自动拥有 name、age 和 eat() 方法
 */
public class Teacher extends Person {   // 关键：extends 关键字

    // 1. 子类特有的属性 （父类没有的）
    private double salary;

    // 2. 构造方法：必须调用父类的构造方法来初始化name和age
    public Teacher(String name, int age, double salary) {
        super(name, age); //调用父类的有参构造（必须写在第一行）
        this.salary = salary;
        System.out.println("子类Teacher的构造方法执行完毕");
    }

    // 3. 子类特有的方法
    public void teach() {
        System.out.println(name + "老师正在上课，月薪 " + salary + " 元。");
    }

    // 4. Getter/Setter
    public double getSalary() {
        return salary;
    }

    public void setSalary() {
        this.salary = salary;
    }
}
