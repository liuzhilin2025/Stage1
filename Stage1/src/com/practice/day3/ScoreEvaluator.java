package com.practice.day3;

import java.util.Scanner;

public class ScoreEvaluator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //1. 提示并获取用户输入的分数
        System.out.print("请输入学生成绩（0-100的整数）：");
        int score = scanner.nextInt();

        //2. 【核心边界校验】先判断输入是否在有效范围内
        // 如果分数小于0 或者 大于100，直接报错并结束程序
        if (score < 0 || score > 100) {
            System.out.println("❌ 无效分数！请输入 0 到 100 之间的整数。");

            //return的作用：立刻结束main方法，后面的等级判断统统不执行
            return;
        }

        // 3. 等级判断（多分支结构）
        // 注意：程序是从上往下依次匹配的，匹配到第一个 true 就跳出去
        if (score >= 90) {
            System.out.println("等级：优秀");
            if (score == 100) {
                System.out.println("满分学霸！！！");
            }
        } else if (score >= 80) {
            System.out.println("等级：良好");
        } else if (score >= 60) {
            System.out.println("等级：及格");
        } else {
            // 只要前面都不满足（即 score < 60），就会掉进这里
            System.out.println("等级：不及格，继续加油！");
        }

        // 4. 关闭资源
        scanner.close();
    }

}


