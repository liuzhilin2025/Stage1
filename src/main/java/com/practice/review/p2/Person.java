package com.practice.review.p2;


public class Person {
    private String name;
    private int age;
    // ★ 创建日志对象（每个类固定写法）★
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}
