package com.practice.day12;

public abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void sleep(){
        System.out.println(name + "睡着了...");
    }

    // 抽象方法：动物必须会叫
    public abstract void makeSound();
}
