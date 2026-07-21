package com.practice.day10;

public class Doctor extends Person{
    private String department;

    public Doctor(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    @Override
    public void eat() {
        System.out.println(name + "医生先洗手，再细嚼慢咽地吃饭。");
    }

    public void work() {
        System.out.println(name + "医生在" + department + "科室工作。");
    }
}
