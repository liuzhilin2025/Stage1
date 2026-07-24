package com.practice.day15;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Collection;
public class PhoneBook {
    public static void main(String[] args) {
        // 1. 创建HashMap实例（Key = 姓名，Value = 电话号码）
        HashMap<String, String> contacts = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        // 预置几条数据，方便测试
        contacts.put("张三", "13800138001");
        contacts.put("李四", "13900139002");
        contacts.put("王五","13700137003");

        while (true) {
            System.out.println("\n========= 电话本管理系统 =========");
            System.out.println("  1. 添加联系人");
            System.out.println("  2. 删除联系人（按姓名）");
            System.out.println("  3. 查询电话号码（按姓名）");
            System.out.println("  4. 查看所有联系人");
            System.out.println("  5. 退出系统");
            System.out.println("==================================");
            System.out.println("请选择操作：");

            int choice = 0;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("请输入1-5的数字。");
                scanner.nextLine();
                continue;
            }

            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("请输入姓名：");
                    String name = scanner.nextLine();
                    if (contacts.containsKey(name)) {
                        System.out.print("联系人已存在，是否覆盖原号码（y/n）：");
                        String confirm = scanner.nextLine();
                        if (!confirm.equalsIgnoreCase("y")) {
                            break;
                        }
                    }
                    System.out.print("请输入电话号码");
                    String phone = scanner.nextLine();
                    contacts.put(name, phone);
                    System.out.println("添加/更新成功！");
                    break;

                case 2:
                    System.out.print("请输入要删除的姓名：");
                    String delName = scanner.nextLine();
                    String removed = contacts.remove(delName);

                    if (removed != null) {
                        System.out.println("已删除" + delName + "（号码：" + removed + "）");
                    } else {
                        System.out.println("未找到联系人：" + delName);
                    }
                    break;

                case 3:
                    System.out.print("请输入要查询的姓名：");
                    String searchName = scanner.nextLine();
                    String phoneNumber = contacts.get(searchName);

                    if (phoneNumber != null) {
                        System.out.println(searchName + "的电话号码是：" + phoneNumber);
                    } else {
                        System.out.println("未找到联系人：" + searchName);
                    }
                    break;

                case 4:
                    if (contacts.isEmpty()) {
                        System.out.println("电话本是空的。");
                    } else {
                        System.out.println("\n--- 通讯录列表（共" + contacts.size() + "人） ---");
                        for (String key : contacts.keySet()) {
                            int index = 1;
                            String value = contacts.get(key);
                            System.out.println(index + ". " + key + " -> " + value);
                            index++;
                        }
                    }
                    break;

                case 5:
                    System.out.println("系统已退出。");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效输入，请输入1-5。");
            }
        }
    }
}
