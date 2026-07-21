package com.practice.day7;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * 学生管理系统 V1.0
 * 功能：命令行菜单交互，实现学生的增删查
 * 核心难点：处理 nextInt() 遗留的换行符问题
 */
public class StudentManager {
    public static void main(String[] args) {
        // 1.准备容器和扫描器
        ArrayList<String> studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // 2.主循环：让菜单反复出现，直到用户选择退出
        while (true) {
            // 打印菜单（美观清晰）
            System.out.println("\n========= 学生管理系统 =========");
            System.out.println(" 1. 添加学生");
            System.out.println(" 2. 删除学生（按姓名）");
            System.out.println(" 3. 查看所有学生");
            System.out.println(" 4. 退出系统");
            System.out.println("================================");
            System.out.println("请选择操作（输入数字）：");

            // 3.获取用户的操作选项
            int choice = scanner.nextInt();

            // ⚠️ 【核心陷阱】吃掉多余的回车键！
            // nextInt() 只读走了数字，但用户按下的“回车符”还留在缓冲区。
            // 如果不加这一行，下一个 nextLine() 会直接读到空字符串，导致“添加学生”时输入不了名字。
            scanner.nextLine();

            //4. 根据选择执行不同操作（switch结构）
            switch (choice) {
                case 1:
                    // -------- 添加学生 --------
                    System.out.print("请输入学生姓名：");
                    String name = scanner.nextLine(); //这里用nextLine才能读取带空格的姓名
                    studentList.add(name);
                    System.out.println("添加成功！当前共有" + studentList.size() + "名学生。");
                    break;

                case 2:
                    // --------- 删除学生 ---------
                    System.out.print("请输入要删除的学生姓名：");
                    String delName = scanner.nextLine();
                    // remove(Object)方法会返回boolean，删除成功返回true，没找到返回false
                    if (studentList.remove(delName)) {
                        System.out.println("删除成功！当前共有" + studentList.size() + "名学生。");
                    } else {
                        System.out.println("未找到名为 '" + delName + "' 的学生，请检查输入。");
                    }
                    break;

                case 3:
                    // ---------查看所有学生 ---------
                    if (studentList.isEmpty()) {    // 优雅地处理空列表
                        System.out.println("当前名花册是空的，请先添加学生。");
                    } else {
                        System.out.println("\n--- 班级花名册共(" + studentList.size() + "人) ---");
                        for (int i = 0; i < studentList.size(); i++) {
                            // 打印序号（i+1）和学生姓名
                            System.out.println(" " + (i + 1) + ". " + studentList.get(i));
                        }
                    }
                    break;

                case 4:
                    // --------- 退出系统 ---------
                    System.out.println("感谢使用，系统已退出。");
                    scanner.close(); //关闭资源
                    return; //直接结束main方法，彻底退出程序

                default:
                    System.out.println("无效输入，请输入1-4之间的数字。");
                    break;
            }
        }
    }
}
