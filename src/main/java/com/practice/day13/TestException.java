package com.practice.day13;

public class TestException {
    public static void main(String[] args) {
        System.out.println("=== 测试 1：油量充足，正常飞行 ===");

        try {
            // 初始化油量50升（充足）
            Helicopter h1 = new Helicopter("阿帕奇", 50);
            h1.addOil(20);  // 再加20升
            h1.fly();  // 正常飞
            h1.fly();  // 再飞一次
        } catch (FuelLowException e) {
            // 只要抛出了FuelLowException，就会进到这里
            System.out.println("飞行终止（异常捕获）：" + e.getMessage());
        }

        System.out.println("\n=== 测试 2：油量不足，强制拦截 ===");

        try {
            // 初始化油量只有5升（严重不足）
            Helicopter h2 = new Helicopter("小鸟直升机", 5);
            h2.fly(); //这行会抛出异常！
        } catch (FuelLowException e) {
            // 程序没有崩溃！而是优雅地提示错误
            System.out.println("飞行终止（异常捕获）：" + e.getMessage());
        }

        System.out.println("\n程序执行完毕，虽然出了异常，但JVM没有崩溃！这就是异常处理的威力！");
    }

}
