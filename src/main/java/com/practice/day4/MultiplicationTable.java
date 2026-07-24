package com.practice.day4;

/**
 * 知识点：for 循环嵌套
 * 目标：打印标准的 9x9 乘法表（梯形）
 */

public class MultiplicationTable {
    public static void main(String[] args) {

        //外层循环：控制行数（1-9）
        for (int i = 1; i <= 9; i++) {
            //内层循环：控制每一行打印的列数（1-i）
            //注意：j <= i,所以第一行只打印1列，第九行打印9列 -> 形成梯形

            for (int j = 1; j <= i; j++) {
                //打印每一个乘法式子，\t是制表符（让列对齐）
                //使用print（不带ln）让他们在同一行
                System.out.print(j + "x" + i + "=" + (i * j) + "\t");
            }

            //每一行打印完毕后，换行（ln起作用了）
            System.out.println();
        }
    }
}
