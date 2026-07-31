package com.practice.week3.AnimalTest;

public class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println("正在吃东西");
    }
}
