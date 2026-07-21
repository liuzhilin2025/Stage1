package com.practice.day5;

import java.util.Random;  // 1. 导入随机数工具
import java.util.Scanner;  // 2. 导入键盘输入工具

public class GuessNumberGame {
    public static void main(String[] args) {
        //1. 生成一个1-100的随机整数
        Random random = new Random();
        // 注意：nextInt(100)生成的是0-99，所以+1变成1-100
        int targetNumber = random.nextInt(100) + 1;

        Scanner scanner = new Scanner(System.in);

        // 2. 计数器：记录用户猜了几次
        int guessCount = 0;

        // 3. 核心游戏循环（不知道猜几次，所以用while）
        System.out.println("猜数字游戏开始！我心里想了一个 1-100 之间的整数。");

        while (true) {    //无限循环，直到猜中才break跳出
            System.out.print("请输入你猜的数字：");
            int guess = scanner.nextInt();
            guessCount++;   //每猜一次，次数加1

            // 判断逻辑（和Day3的if-else if 类似，但用在游戏里）
            if (guess < targetNumber) {
                System.out.println("太小了，再大一点！");
            } else if (guess > targetNumber) {
                System.out.println("太大了，再小一点！");
            } else {
                // guess == targetNumber,猜中了！
                System.out.println("恭喜你猜对了！答案就是" + targetNumber);
                System.out.println("你一共猜了" + guessCount + "次。");

                break;  //跳出while循环，游戏结束 因为只有“猜中”的时候，我们才希望游戏结束（跳出循环）
            }

            if (guessCount == 10) {
                System.out.println("机会用尽！答案是" + targetNumber);

                break;
            }
        }

        scanner.close();
        System.out.println("游戏结束，欢迎下次再玩!");
    }
}
