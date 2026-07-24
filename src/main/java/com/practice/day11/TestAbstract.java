package com.practice.day11;

public class TestAbstract {
    public static void main(String[] args) {
        // 1. 体验多态的完美结合（父类引用指向子类）
        Animal a1 = new Dog("拉布拉多");
        Animal a2 = new Cat("布偶猫");
        Animal a3 = new Bird("布谷鸟");

        // 2. 调用重写后的方法（多态）
        a1.makeSound();
        a2.makeSound();
        a3.makeSound();

        // 3. 调用父类已有的具体方法（复用）
        a1.sleep();
        a2.sleep();
        a3.sleep();

        // 4. 验证抽象类不能被实例化
        // Aniaml a = new Animal("wuwa"); // 这行会报错！抽象类不能new！
    }
}
