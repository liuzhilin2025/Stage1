package com.practice.day16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class TestSort {

    public static void main(String[] args) {
        // 准备一些乱序的学生数据
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(3, "王五"));
        students.add(new Student(1, "张三"));
        students.add(new Student(4, "李小明"));
        students.add(new Student(2, "赵四"));

        System.out.println("--- 原始顺序（乱序） ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // 2. 使用Comparable（默认按id排序）
        Collections.sort(students);
        System.out.println("\n--- 按学号升序（Comparable 默认排序） ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // 3. 使用Comparator（按姓名长度排序）
        // 方法1：使用单独定义的比较器类
        Collections.sort(students, new NameLengthComparator());
        System.out.println("\n--- 按姓名排序（外部 Comparator） ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // 4. 匿名内部类
        // 假如我只想按临时姓名逆序（Z-A）排一次，不想专门建个类
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s2.getName().compareTo(s1.getName());
            }
        });
        System.out.println("\n--- 按姓名降序（匿名内部类 Comparator） ---");
        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s2.getId() - s1.getId();
            }
        });
        System.out.println("\n--- 按id降序（匿名内部类Comparator） ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
