package com.practice.day12;

public class Fish extends Animal implements Swimmable {

    public Fish(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "咕噜咕噜...");
    }

    @Override
    public void swim() {
        System.out.println(name + "正在水里欢快地游着");
    }

}
