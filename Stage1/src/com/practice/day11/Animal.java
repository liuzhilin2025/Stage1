package com.practice.day11;

/**
 * 抽象类：动物
 * 1. 用 abstract 修饰类
 * 2. 可以有自己的普通属性和方法（复用）
 * 3. 也可以有抽象方法（只声明，不实现，逼迫子类必须重写）
 */
public abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    // 普通具体方法：所有动物都会睡觉，动作完全一样，直接继承复用
    public void sleep() {
        System.out.println(name + "正在呼呼大睡...");
    }

    // ★★★ 抽象方法：所有动物都会叫，但叫声各不相同 ★★★
    // 没有方法体（没有大括号），直接以分号结尾
    // 强制要求：所有非抽象的子类，必须重写这个方法！
    public abstract void makeSound();


}
