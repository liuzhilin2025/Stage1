package com.practice.day11;

public class Bird extends Animal{
    public Bird(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "叽叽喳喳！");
    }

    public void fly() {
        System.out.println(name + "正在飞翔");
    }
}
