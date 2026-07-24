package com.practice.day10;

public class Student extends Person {
    private int score;

    public Student(String name, int age, int score) {
        super(name, age);
        this.score = score;
    }

    @Override
    public void eat() {
        System.out.println(name + "学生狼吞虎咽地吃！");
    }

    public void study() {
        System.out.println(name + "正在学习，考了" + score + "分。");
    }
}
