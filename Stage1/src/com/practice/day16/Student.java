package com.practice.day16;

public class Student implements Comparable<Student> {
    // 1. 私有属性（封装：不让外部直接修改，必须通过方法来操作）
    private int id;        // 学号
    private String name;   // 姓名

    // 2. 构造方法（用来创建对象时赋值，比如new Student(1, "张三")）
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Getter和Setter(对外提供访问私有属性的通道)
    // 快捷键：在IDEA中按Alt + Insert，选择Getter and Setter，全选后点OK生成
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    // 核心：实现Comparable接口到compareTo 方法
    // 定义”默认怎么比“：按id从小到大排
    @Override
    public int compareTo(Student o) {
        // 返回负数：当前对象（this）小于传入对象（o）
        // 返回正数：当前对象（this）大于传入对象（o）
        // 返回0：相等
        return this.name.compareTo(o.name);
        // 如果按姓名排序，则是this.name.compareTo(o.name);
    }
}
