package com.practice.review.basic.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestManager {
    public static void main(String[] args) {
        List<Student> student = new ArrayList<>();

        student.add(new Student("张三", 90, "c1"));
        student.add(new Student("李四", 85, "c1"));
        student.add(new Student("王五", 70, "c4"));
        student.add(new Student("赵六", 99, "c2"));
        student.add(new Student("秦七", 82, "c3"));
        student.add(new Student("曼巴", 67, "c2"));

        List<Student> sorted = new ArrayList<>(student);
        Collections.sort(sorted, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s2.getScore() - s1.getScore();
            }
        });

        System.out.println("--- 按分数降序（匿名内部类 Comparator） ---");
        for (Student s : sorted) {
            System.out.println(s);
        }

        System.out.println("\n--- 按分数查找（binarySearch） ---");
        // 创建一个目标对象作为搜索键（只有分数是关键，名字不影响搜索）
        Student target = new Student("李四", 85, "c1");

        // 使用和排序时相同的比较器（只比较分数）
        int index = Collections.binarySearch(sorted, target, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                // ★ 注意：排序是降序（s2 - s1），搜索时必须一致！
                return s2.getScore() - s1.getScore();
            }
        });

        if (index >= 0) {
            System.out.println("找到李四（分数85），在排序后的位置：" + index);
        } else {
            System.out.println("未找到李四（分数85）");
        }


        System.out.println("\n分数在 80-90 分之间的学生名单：");
        for (Student s : student) {
            if (s.getScore() >= 80 && s.getScore() <= 90) {
                System.out.println(s);
            }
        }
    }
}


//  题目：创建一个 Student 类，包含 String name、int score、String classId（班级号）。
//要求：
//1. 创建 ArrayList<Student>，存入 6 个不同班级、不同分数的学生。
//2. 使用 Comparator 匿名内部类，按分数从高到低排序。
//3. 使用 Collections.binarySearch（需先排序）查找分数为 85 分的“李四”是否存在（提示：binarySearch 需要传入 List 和 key，由于是对象，需确保 equals 重写）。
//4. 打印出分数在 80-90 分之间的学生名单（手动遍历过滤，不要用 Stream）。