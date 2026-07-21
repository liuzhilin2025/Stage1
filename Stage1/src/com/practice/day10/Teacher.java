package com.practice.day10;

public class Teacher extends Person {
    private double salary;

    public Teacher(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void eat() {
        System.out.println(name + "老师一边看教案一边吃饭。");
    }

    public void teach() {
        System.out.println(name + "正在上课，月薪" + salary + "元。");
    }
}
