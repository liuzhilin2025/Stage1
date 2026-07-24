package com.practice.day13;

public class Helicopter extends Airplane{

    public Helicopter(String name, int fuel) {
        super(name, fuel);
    }

    @Override
    public void fly() throws FuelLowException {
        // 业务规则：油量少于10升就不准飞！
        if (fuel < 10) {
            // 手动抛出异常！程序会立刻跳转到catch块
            throw new FuelLowException(name + "油量不足（当前" + fuel + "升），至少需要10升才能起飞！");
        }
        System.out.println(name + "直升机螺旋桨轰鸣，垂直起飞！消耗燃油5升。");
        fuel -= 5; //飞一次耗油5升
    }
}

