package com.practice.review.p13;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Student s1 = new Student("张三", 90);
        Student s2 = new Student("李四", 99);
        Student s3 = new Student("王五", 80);
        Student s4 = new Student("赵六", 74);
        Student s5 = new Student("秦七", 60);
        Student s6 = new Student("曼巴", 87);

        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        list.add(s6);
        list.add(new Student("李九", 78));

        ArrayList<Student> sorted = new ArrayList<>(list);
        Collections.sort(sorted, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getScore(), s1.getScore());
            }
        });
        for (Student s : sorted) {
            System.out.println(s);
        }

        System.out.println("\n🏆 前三名：");
        for (int i = 0; i < 3 && i < sorted.size(); i++) {
            System.out.println("第" + (i + 1) + "名：" + sorted.get(i));
        }

        double sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i).getScore();
        }
        double average = sum / list.size();
        System.out.println("\n所有学生的平均分为：" + average);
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