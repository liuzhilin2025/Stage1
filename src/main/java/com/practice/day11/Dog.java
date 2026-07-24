package com.practice.day11;

public class Dog extends Animal{

    public Dog(String name) {
        super(name);  //必须调用父类构造器
    }

    // 强制实现（如果不写，编辑会报红）只要是重写父类方法，@Override是必须加的
    @Override
    public void makeSound() {
        System.out.println(name + "汪汪汪！");
    }

    // 狗特有的方法
    public void watchDoor() {
        System.out.println(name + "正在看门。");
    }
}
