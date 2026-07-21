package com.practice.day12;

public class TestInterface {
    public static void main(String[] args) {
        // 1. 普通多态（父类引用指向子类）
        Animal a1 = new Bird("信天翁");
        Animal a2 = new Fish("小丑鱼");
        Animal a3 = new Duck("丑小鸭");

        a1.makeSound();
        a2.makeSound();
        a3.makeSound();

        a1.sleep();
        a2.sleep();

        // 2. 接口的多态（不看“是什么”，只看“有没有证”）
        Flyable f1 = new Bird("燕子");
        Flyable f2 = new Bird("唐老鸭");
        // Flyable f3 = new Fish("鲤鱼");  //报错！鱼没有实现Flyable

        f1.fly();
        f2.fly();

        Swimmable s1 = new Duck("丑小鸭");
        Swimmable s2 = new Fish("草鱼");

        s1.swim();
        s2.swim();
    }
}
