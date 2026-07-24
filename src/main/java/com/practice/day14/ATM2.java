package com.practice.day14;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class ATM2 {

    //定义一个全局的时间格式工具
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 1000.00;
        String password = "123456";
        ArrayList<String> transactions = new ArrayList<>();

        while (true) {
            // 打印菜单
            System.out.println("\n========= 欢迎使用 ATM 2.0（防弹版）=========");
            System.out.println("  1. 存款");
            System.out.println("  2. 取款");
            System.out.println("  3. 查询余额");
            System.out.println("  4. 修改密码");
            System.out.println("  5. 查看流水");
            System.out.println("  6. 退出");
            System.out.println("============================================");
            System.out.println("请选择操作：");

            int choice = 0;
            //核心改造1：使用try-catch处理输入选项
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("错误：请输入数字（1-6），不要输入字母！");
                scanner.nextLine();  // 清空错误输入,如abc
                continue;  //跳回循环开头
            }
            scanner.nextLine();  // 吃回车（虽然这里用了try，但习惯保留）



            switch (choice) {
                case 1:
                    // --------- 存款 ---------
                    System.out.println("请输入存款金额：");
                    double depositAmount = 0;
                    try {
                        depositAmount = scanner.nextDouble();
                    } catch (Exception e) {
                        System.out.println("金额格式错误，请输入数字。");
                        scanner.nextLine();
                        break; // 跳出case，回到主菜单
                    }

                    // 核心改造2：校验负数
                    if (depositAmount <= 0) {
                        System.out.println("金额无效：存款金额必须大于0！");
                    } else {
                        balance += depositAmount;
                        // 核心改造3：带上时间戳
                        String now = LocalDateTime.now().format(FORMATTER);
                        String record = "【存款】" + now + " 存入" + depositAmount + "元，余额：" + balance;
                        transactions.add(record);
                        System.out.println("存款成功！[" + now + "]存入" + depositAmount + "元，当前余额：" + balance);
                    }
                    break;

                case 2:
                    // --------- 取款 ----------
                    System.out.print("请输入取款金额（必须是100的整数倍）：");
                    double withdrawAmount = 0;
                    try {
                        withdrawAmount = scanner.nextDouble();
                    } catch (Exception e) {
                        System.out.println("金额格式错误！请输入数字。");
                        scanner.nextLine();
                        break;
                    }

                    // 多重业务校验
                    if (withdrawAmount <= 0) {
                        System.out.println("金额无效：取款金额必须大于0！");
                    } else if (withdrawAmount % 100 != 0) {
                        System.out.println("取款失败：金额必须是100的整数倍！");

                    } else if (withdrawAmount > balance) {
                        System.out.println("取款失败：余额不足！（当前余额：" + balance + "）");

                    } else {
                        balance -= withdrawAmount;
                        String now = LocalDateTime.now().format(FORMATTER);
                        String record = "【取款】" + now + " 支出" + withdrawAmount + "元，余额：" + balance;
                        transactions.add(record);
                        System.out.println("取款成功！[" + now + "]支出" + withdrawAmount + "元，剩余金额：" + balance);
                    }
                    break;

                case 3:
                    String now = LocalDateTime.now().format(FORMATTER);
                    System.out.println("[" + now + "] 当前余额位：" + balance + "元。");
                    break;

                case 4:
                    System.out.print("请输入旧密码：");
                    String oldPwd = scanner.nextLine();
                    if (!oldPwd.equals(password)) {
                        System.out.println("密码错误，操作取消！");
                        break;
                    }
                    System.out.print("请输入新密码（6位数字）：");
                    String newPwd = scanner.nextLine();
                    if (newPwd.length() != 6) {
                        System.out.println("密码长度必须为6位！");
                    } else {
                        password = newPwd;
                        String now2 = LocalDateTime.now().format(FORMATTER);
                        System.out.println("密码修改成功！[" + now2 + "] 密码已更新。");
                    }
                    break;


                case 5:
                    System.out.println("\n========= 交易流水明细 =========");
                    if (transactions.isEmpty()) {
                        System.out.println("暂无交易记录。");
                    } else {
                        for (int i = 0; i < transactions.size(); i++) {
                            System.out.println(" " + (i + 1) + ". " + transactions.get(i));
                        }
                        System.out.println("==============================");
                        System.out.println(" 共" + transactions.size() + "条记录。");
                    }
                    break;



                case 6:
                    System.out.println("感谢使用，系统已安全退出。");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效选项，请输入1-6。");
            }
        }
    }
}
