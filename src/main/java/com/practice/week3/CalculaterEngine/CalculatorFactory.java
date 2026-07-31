package com.practice.week3.CalculaterEngine;

import java.util.Scanner;

public class CalculatorFactory {
    public static Operation getOperation(String operation) {
        switch (operation) {
            case "+":
                return new AddOperation();
            case "-":
                return new SubOperation();
            case "*":
                return new MulOperation();
            case "/":
                return new DivOperation();
            default:
                throw new IllegalArgumentException("非法运算符: " + operation + "，仅支持 + - * /");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("简易计算器已启动，请输入表达式（格式：数字 + 运算符 + 数字），输入 exit 退出。");
        while (true) {
            System.out.println("请输入表达式：");
            String line = sc.nextLine().trim();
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
                String operation = parts[1];
                Operation op = getOperation(operation);
                double result = op.calculate(a, b);
                System.out.println("结果：" + a + " " + operation + " " + b + " = " + result);
            } catch (NumberFormatException e) {
                System.out.println("输入错误：请确保输入的是有效数字。");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("输入错误：" + e.getMessage());
            }

        }
        sc.close();
    }

}

