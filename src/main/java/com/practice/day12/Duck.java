package com.practice.day12;

public class Duck extends Animal implements Flyable, Swimmable {

    public Duck(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "嘎嘎嘎嘎~");
    }

    @Override
    public void fly() {
        System.out.println(name + "遇到了鳄鱼，正拼命地扑棱着翅膀逃跑！");
    }

    @Override
    public void swim() {
        System.out.println(name + "逃过一劫，正在一个小池塘里悠闲地划水");
    }


}
