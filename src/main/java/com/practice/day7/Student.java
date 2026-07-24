package com.practice.day7;

/**
 * 学生类（实体类 / POJO）
 * 作用：作为数据的载体，描述一个学生的基本信息
 */
public class Student {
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
}
