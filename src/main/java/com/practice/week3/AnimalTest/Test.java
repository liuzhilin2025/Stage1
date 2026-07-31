package com.practice.week3.AnimalTest;

public class Test {
    public static void main(String[] args) {
        Animal a = new Dog("金毛");
        Animal b = new Cat("布偶");

        a.eat();
        b.eat();
        Dog c = new Dog("哈士奇");
        c.bark();
    }
}
