package com.practice.day10;

public class TestPolymorphism {

    public static void printPersonInfo(Person p) {
        System.out.println("姓名：" + p.getName() + "，年龄：" + p.getAge());
        p.eat();  // 这里调用eat(),体会多态
    }
    public static void main(String[] args) {
        // 1. 普通用法（子类引用指向子类对象）
        Teacher t = new Teacher("张岱", 40, 20000);
        Student s = new Student("李瑞", 18, 100);
        Doctor d = new Doctor("赖峥嵘", 35, "儿科");

        // 2. ★★★ 多态的核心用法：父类引用指向子类对象 ★★★
        Person p1 = new Teacher("赵子涵", 35, 20000);
        Person p2 = new Student("刘彻", 20, 88);
        Person p3 = new Doctor("王腾", 29, "脑科");

        // 3. 调用eat()
        System.out.println("--- 普通调用 （子类引用） ---");
        t.eat();
        s.eat();
        d.eat();

        System.out.println("\n--- 多态调用 （父类引用） ---");
        p1.eat();  // 虽然 p1 是 Person 类型，但执行的是 Teacher 的 eat()
        p2.eat();  // 执行Student的eat()
        p3.eat();  // 执行Doctor的eat()

        // 4. 多态的局限性：父类引用只能调用父类中有的方法
        // p1.teach(); // 编译报错！Person类型没有teach()方法
        // 如果想调用子类特有方法，需要强制类型转换（向下转型）
        if (p1 instanceof Teacher) {
            Teacher realTeacher = (Teacher) p1;
            realTeacher.teach();  //现在可以调用了
        }

        System.out.println("\n--- 特殊调用 ---");
        printPersonInfo(p1);
        printPersonInfo(p2);
        printPersonInfo(p3);
    }
}
