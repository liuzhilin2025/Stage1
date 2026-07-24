package com.practice.day9;

/**
 * 父类（超类）：人
 * 提取出 Teacher 和 Student 共有的属性和方法
 */
public class Person {
    // 1. 共有属性（用protected修饰，允许子类进行访问，但更推荐用privat + getter）
    protected String name;
    protected int age;

    // 2. 构造方法（注意：无参构造和有参构造）
    public Person() {
        System.out.println("父类无参构造被调用");
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("父类有参构造被调用");
    }

    // 3. 共有的行为
    public void eat() {
        System.out.println(name + "正在吃饭。 ");
    }

    // 4. Getter和Setter（为了封装，虽然用protected，但正规项目一般也提供get/set）
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
