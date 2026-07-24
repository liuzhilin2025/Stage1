package com.practice.day7;

import java.util.Scanner;
import java.util.ArrayList;

public class StudentManager2 {
    public static void main(String[] args) {
        // 改动点1：容器里装的不再是String，而是Student对象
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int nextId = 1; // 自增学号生成器，方便自动编号

        while (true) {
            System.out.println("\n========= 学生管理系统 =========");
            System.out.println(" 1. 添加学生");
            System.out.println(" 2. 删除学生（按学号）");
            System.out.println(" 3. 查看所有学生");
            System.out.println(" 4. 退出系统");
            System.out.println("====================");
            System.out.print("请选择操作：");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // 添加逻辑改造
                    System.out.print("请输入学生姓名：");
                    String name = scanner.nextLine();

                    // 创建Student对象，学号自动生成（从1开始递增）
                    Student newStudent = new Student(nextId, name);
                    studentList.add(newStudent);

                    System.out.println("添加成功！学号为" + nextId + "，当前共" + studentList.size() + "名学生。");
                    nextId++; //学号自增，下一个同学学号 +1
                    break;

                case 2:
                    // 删除逻辑改造
                    System.out.print("请输入要删除的学号：");
                    int delId = scanner.nextInt();
                    scanner.nextLine();

                    // 标志位：记录是否找到了这个学生 布尔类型只有两种可能 true 或 false
                    boolean found = false;

                    // 遍历列表，逐个对比学号
                    for (int i = 0; i < studentList.size(); i++) {
                        // 取出当前遍历到的学生对象，用getId()获取学号
                        if (studentList.get(i).getId() == delId) {
                            studentList.remove(i);  //按索引删除
                            found = true;
                            System.out.println("删除成功！当前总共" + studentList.size() + "名学生。");
                            break;  //删除成功后立刻跳出循环，防止并发修改异常
                        }
                    }

                    if (!found) {
                        System.out.println("未找到学号为" + delId + "的学生，请检查输入。");
                    }
                    break;

                case 3:
                    if (studentList.isEmpty()) {
                        System.out.println("当前花名册是空的。");
                    } else {
                        System.out.println("\n--- 班级花名册（共" + studentList.size() + "人） ---");
                        for (int i = 0; i < studentList.size(); i++) {
                            // 取出每个学生对象，用getter获取id和name
                            Student s = studentList.get(i);
                            System.out.println(" " + (i + 1) + ". 学号：" + s.getId() + "，姓名：" + s.getName());
                        }
                    }
                    break;

                case 4:
                    System.out.println("系统已退出。");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效输入，请输入1-4。");
                    break;
            }
        }
    }
}
