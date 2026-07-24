package com.practice.day11;

public class Cat extends Animal{

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "喵喵喵~");
    }

    public void catchMouse() {
        System.out.println(name + "正在抓老鼠！");
    }

    @Override
    public void sleep() {
        System.out.println(name + "正睡得安详...");
    }
}
