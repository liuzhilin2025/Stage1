package com.practice.day12;

public class FighterPlane extends Airplane implements Flyable{
    public FighterPlane(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(name + "引擎轰鸣，冲向云霄！");
    }

    @Override
    public void Fire() {
        System.out.println(name + "正在对地疯狂扫射！！！");
    }
}
