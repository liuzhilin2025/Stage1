package com.practice.review.basic.p1;

public class Student {
    private String name;
    private int score;
    private String classId;

    public Student(String name, int score, String classId) {
        this.name = name;
        this.score = score;
        this.classId = classId;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public String getClassId() {
        return classId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", score=" + score +
                ", classId='" + classId + '\'' +
                '}';
    }
}


// 题目：创建一个 Student 类，包含 String name、int score、String classId（班级号）。
//要求：
//1. 创建 ArrayList<Student>，存入 6 个不同班级、不同分数的学生。
//2. 使用 Comparator 匿名内部类，按分数从高到低排序。
//3. 使用 Collections.binarySearch（需先排序）查找分数为 85 分的“李四”是否存在（提示：binarySearch 需要传入 List 和 key，由于是对象，需确保 equals 重写）。
//4. 打印出分数在 80-90 分之间的学生名单（手动遍历过滤，不要用 Stream）。