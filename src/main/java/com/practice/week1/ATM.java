package com.practice.week1;

import java.util.Scanner;


public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 1000.00;
        String Password = "123456";

        while (true) {
            System.out.println("\n========= 欢迎使用ATM =========");
            System.out.println(" 1. 存款");
            System.out.println(" 2. 取款");
            System.out.println(" 3. 查询余额");
            System.out.println(" 4. 修改密码");
            System.out.println(" 5. 退出");
            System.out.println("==============================");
            System.out.println("请选择操作（输入数字）：");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("请输入存款金额：");
                    double deposited = scanner.nextDouble();
                    if (deposited <= 0) {
                        System.out.println("金额无效！请重新输入。");
                    } else {
                        balance += deposited;
                        System.out.println("当前余额为：" + balance + "元。");
                    }
                    break;

                case 2:
                    System.out.print("请输入取款金额：");
                    int withdrawAmount = scanner.nextInt();
                    if (withdrawAmount % 100 == 0 & withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        System.out.println("取款成功！当前余额为：" + balance + "元。");
                    } else if (withdrawAmount % 100 == 0 & withdrawAmount > balance) {
                        System.out.println("取款失败！余额不足！！！");
                    } else {
                        System.out.println("取款失败！取款金额必须是100的整数倍。");
                    }
                    break;

                case 3:
                    System.out.println("当前余额为" + balance + "元。");
                    break;

                case 4:
                    System.out.println("请输入旧密码：");
                    String oldPassword = scanner.nextLine();
                    if (oldPassword.equals(Password)) {
                        System.out.println("密码正确，请输入‘新密码’：");
                        String newPassword = scanner.nextLine();
                        if (newPassword.length() == 6) {
                            Password = newPassword;
                            System.out.println("密码修改成功！");
                        } else {
                            System.out.println("密码长度必须为6位！");
                        }
                    } else {
                        System.out.println("密码错误，操作取消");
                    }
                    break;

                case 5:
                    System.out.println("感谢使用，系统已退出。");
                    scanner.close(); //关闭资源
                    return; //直接结束main方法，彻底退出程序

                default:
                    System.out.println("无效输入，请输入1-5之间的数字。");
                    break;

            }
        }

    }
}
