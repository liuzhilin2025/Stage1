package com.practice.day9;

public class Doctor extends Person {
    private String department;

    public Doctor(String name, int age, String department) {
        super(name, age);
        this.department = department;
        System.out.println("子类Doctor的构造方法执行完毕");
    }

    public void work() {
        System.out.println(name + "医生在" + department + "科室工作。");
    }

    @Override  // 这叫注解，告诉编译器：我要重写父类方法
    public void eat() {
        System.out.println(name + "医生洗了手，正在吃饭。");
    }
}
