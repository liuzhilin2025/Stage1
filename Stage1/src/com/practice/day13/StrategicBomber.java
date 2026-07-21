package com.practice.day13;

public class StrategicBomber extends Airplane{

    public StrategicBomber(String name, int fuel) {
        super(name, fuel);
    }

    @Override
    public void fly() throws FuelLowException {
        if (fuel < 25) {
            throw new FuelLowException(name + "油量不足（当前" + fuel + "升），至少需要25升才能起飞！");
        }
        System.out.println(name + "发动机轰鸣，滑跃起飞！");
        fuel -= 15;
    }
}
