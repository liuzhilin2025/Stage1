package com.practice.day12;

public class Bird extends Animal implements Flyable {


    public Bird(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "叽叽喳喳！");
    }

    // 实现接口中的抽象方法
    @Override
    public void fly() {
        System.out.println(name + "扑棱着翅膀飞走了！");
    }

}
