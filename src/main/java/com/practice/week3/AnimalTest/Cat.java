package com.practice.week3.AnimalTest;

public class Cat extends Animal{
    public Cat(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println("猫在吃鱼");
    }

    public void meow() {
        System.out.println("喵喵喵~");
    }
}
