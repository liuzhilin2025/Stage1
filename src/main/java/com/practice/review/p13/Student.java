package com.practice.review.p13;

public class Student {
    protected String name;
    protected double score;

    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", score=" + score +
                '}';
    }
}












// 题目：创建一个 Student 类，包含 String name 和 double score。
//要求：
//
//在 main 中创建一个 ArrayList<Student>，添加 5 个学生（分数随意）。
//
//使用匿名内部类 Comparator，按分数从高到低排序。
//
//打印出前三名学生的姓名和分数（即榜单）。
//
//计算并打印所有学生的平均分。