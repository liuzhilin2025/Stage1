package com.practice.day13;

public class FighterPlane extends Airplane{
    public FighterPlane(String name, int fuel) {
        super(name, fuel);
    }

    @Override
    public void fly() throws FuelLowException {
        if (fuel < 20) {
            throw new FuelLowException(name + "油量不足（当前" + fuel + "升），至少需要20升才能起飞！");
        }
        System.out.println(name + "引擎轰鸣，咆哮起飞！");
        fuel -= 10;
    }
}
