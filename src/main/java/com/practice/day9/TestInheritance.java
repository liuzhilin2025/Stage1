package com.practice.day9;

public class TestInheritance {
    public static void main(String[] args) {
        // 1. 创建老师对象
        Teacher teacher = new Teacher("张良", 30, 15000);
        teacher.eat(); //调用父类的方法（虽然Teacher里没写，但继承来了！）
        teacher.teach(); //调用自己的方法

        System.out.println("--------------------");

        // 2. 创建学生对象
        Student student = new Student("李睿", 20 , 90);
        student.eat(); //调用父类的方法
        student.study(); //调用自己的方法

        // 3. 创建医生对象
        Doctor doctor = new Doctor("马良", 35, "第二");
        doctor.eat();
        doctor.work();
    }
}
