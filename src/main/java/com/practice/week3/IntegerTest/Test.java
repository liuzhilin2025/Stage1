package com.practice.week3.IntegerTest;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("请输入一个整数：");
            String line = sc.nextLine();

            if (line.equalsIgnoreCase("exit")) {
                System.out.println("bye~");
                break;
            }

            if (line.isEmpty()) {
                continue;
            }
            try {
                int a = Integer.parseInt(line);
                list.add(a);
            } catch (NumberFormatException e) {
                System.out.println("输入错误：请输入一个整数。");
            }
        }
        sc.close();
        int sum = 0;
        for (Integer i : list) {
            sum += i;
        }
        System.out.println("列表中所有数字的和为：" + sum);
    }
}
