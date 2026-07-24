package com.practice.day5;

import java.util.Scanner;
import java.util.Random;

public class example2 {
    public static void main(String[] args) {
        Random random = new Random();
        int targetNumber = random.nextInt(1000) + 1;

        Scanner scanner = new Scanner(System.in);


        int guessCount = 0;
        System.out.println("猜数字游戏开始！我心里想了一个1-1000的整数。");

        while (true) {
            System.out.print("请输入你猜的数字：");
            int guess = scanner.nextInt();
            guessCount++;

            if (guess < targetNumber) {
                System.out.println("太小了，再大一点！");
            } else if (guess > targetNumber) {
                System.out.println("太大了，再小一点！");
            } else {
                System.out.println("恭喜你猜对了！答案就是" + targetNumber);
                System.out.println("你一共猜了" + guessCount + "次。");

                break;
            }

            if (guessCount == 10) {
                System.out.println("机会用尽！答案就是" + targetNumber);

                break;
            }
        }



        scanner.close();
        System.out.println("游戏结束，欢迎下次再玩！");
    }
}
