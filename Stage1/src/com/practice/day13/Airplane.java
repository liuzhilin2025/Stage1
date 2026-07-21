package com.practice.day13;

public abstract class Airplane {
    protected String name;
    protected int fuel;  // 燃油量（单位：升）

    public Airplane(String name, int fuel) {
        this.name = name;
        this.fuel = fuel;
    }

    // 加油方法（普通方法，子类直接复用）
    public void addOil(int amount) {
        fuel += amount;
        System.out.println(name + "加油" + amount + "升，当前油量：" + fuel + "升。");
    }

    // 开火方法（普通方法）
    public void fire() {
        System.out.println(name + "开火！哒哒哒！");
    }

    // 抽象方法：飞行（强制子类实现）
    // 注意：这里我们声明throws FuelLowException，强制子类也处理异常
    public abstract void fly() throws FuelLowException;
}
