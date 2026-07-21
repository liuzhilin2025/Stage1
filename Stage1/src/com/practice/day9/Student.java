package com.practice.day9;

/**
 * 子类：学生
 */
public class Student extends Person {
    private int score;

    public Student(String name, int age, int score) {
        super(name, age);
        this.score = score;
        System.out.println("子类Student的构造方法执行完毕");
    }

    public void study() {
        System.out.println(name + "同学正在学习，最近一次考试 " + score + " 分。");
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
