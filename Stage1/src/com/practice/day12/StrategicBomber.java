package com.practice.day12;

public class StrategicBomber extends Airplane implements Flyable{
    public StrategicBomber(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(name + "引擎轰鸣，冲向云霄！");
    }

    @Override
    public void Fire() {
        System.out.println(name + "投掷了两枚GBU-57钻地弹。");
    }
}
