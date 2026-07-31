package com.practice.review.basic.p7;

import java.util.Scanner;
public class Calculater {
    public static double calculate(double a, double b, char op) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("除数不能为0");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("非法运算符: " + op + "，仅支持 + - * /");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("简易计算器已启动，请输入表达式（格式：数字 + 运算符 + 数字），输入 exit 退出。");

        while (true) {
            System.out.print("请输入表达式：");
            String line = scanner.nextLine().trim();

            if (line.equalsIgnoreCase("exit")) {
                System.out.println("bye~");
                break;
            }

            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("输入格式错误，请使用：数字 运算符 数字 （用空格分隔） ");
                continue;
            }

            try {
                double a = Double.parseDouble(parts[0]);
                double b = Double.parseDouble(parts[2]);
                char op = parts[1].charAt(0);
                double result = calculate(a, b, op);
                System.out.println("结果：" + result);
            } catch (NumberFormatException e) {
                System.out.println("输入错误：请确保输入的是有效数字。");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("计算错误：" + e.getMessage());
            } catch (Exception e) {
                System.out.println("发生未知错误：" + e.getMessage());
            }
        }
        scanner.close();
    }
}
