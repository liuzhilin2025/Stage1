package com.practice.week2;

import com.practice.day16.Student;

public abstract class Device implements Comparable<Device> {
    protected String name;
    protected double power;

    public Device(String name, double power) {
        this.name = name;
        this.power = power;
    }

    public void turnOn() {
        System.out.println("设备正在启动...");
    }

    public abstract void work();

    @Override
    public String toString() {
        return "Device{ name = " + name + ", power = " + power + " 瓦特 }";
    }

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }

    @Override
    public int compareTo(Device o) {
        return (int)(this.power - o.power);
    }


    public String getName() {
        return name;
    }
}
