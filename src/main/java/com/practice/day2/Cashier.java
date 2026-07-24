package com.practice.day2;

import java.util.Scanner;  //导入工具类：Scanner 负责读取在控制台键盘输入的内容

public class Cashier {
    public static void main(String[] args) {
        //1. 创建Scanner对象 （扫描器），System.in代表从键盘获取数据
        Scanner scanner = new Scanner(System.in);


        //2. 提示语与数据录入
        System.out.print("请输入商品单价：");
        int price = scanner.nextInt(); // nextInt()：读取用户输入的整数，赋值给“单价”变量

        System.out.print("请输入购买数量：");
        int count = scanner.nextInt(); // nextInt()：读取整数，赋值给“数量”变量

        System.out.print("请输入折扣(如0.8)：");
        double discount = scanner.nextDouble(); // nextDouble()：读取小数，赋值给“折扣”变量

        // 注意：int 类型与 double 类型运算时，Java 会自动将 int 提升为 double，所以结果用 double 接收
        double total = price * count * discount;

        // 4. 输出购物小票（使用 println 让每一条信息独占一行，清晰美观）
        System.out.println("商品单价：" + price);
        System.out.println("购买数量" + count);
        System.out.println("折扣率：" + discount);
        System.out.println("最终应付金额" + total);


        // 5. 关闭资源（好习惯）：释放 Scanner 占用的系统内存，防止资源泄漏
        scanner.close();
    }
}
