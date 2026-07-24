package com.practice.day10;

public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 父类的方法（子类可以重写）
    public void eat() {
        System.out.println(name + "正在吃饭 （普通吃法）。");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }


}
