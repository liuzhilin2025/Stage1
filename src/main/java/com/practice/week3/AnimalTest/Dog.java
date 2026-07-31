package com.practice.week3.AnimalTest;

public class Dog extends Animal{
    public Dog(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println("狗在啃骨头");
    }

    public void bark() {
        System.out.println(name + "汪汪叫~");
    }
}
