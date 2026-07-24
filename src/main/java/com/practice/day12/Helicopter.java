package com.practice.day12;

public class Helicopter extends Airplane implements Flyable{

    public Helicopter(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(name + "引擎轰鸣，冲向云霄！");
    }

    @Override
    public void Fire() {
        System.out.println(name + "发射了两枚响尾蛇导弹！");
    }
}
