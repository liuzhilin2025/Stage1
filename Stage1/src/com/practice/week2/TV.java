package com.practice.week2;

public class TV extends Device{

    protected int size;

    public TV(String name, double power, int size) {
        super(name, power);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    @Override
    public void work() {
        System.out.println(name + "正在播放动画片...");
    }


}
