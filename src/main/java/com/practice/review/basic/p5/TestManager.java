package com.practice.review.basic.p5;

import java.util.*;
public class TestManager {
    public static void main(String[] args) {
        Library lib = new Library();

        // 添加书籍
        Book b1 = new Book("Java入门", "张三", "ISBN001", 59.0);
        Book b2 = new Book("Python基础", "李四", "ISBN002", 49.0);
        Book b3 = new Book("Java进阶", "张三", "ISBN003", 69.0);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        // 测试异常：重复添加
        try {
            lib.addBook(b1);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        // 按作者查找
        System.out.println("张三的书籍：");
        for (Book b : lib.findByAuthor("张三")) {
            System.out.println(b);
        }

        // 按标题模糊查找
        System.out.println("包含 'Java' 的书籍：");
        for (Book b : lib.findByTitle("Java")) {
            System.out.println(b);
        }

        // 删除书籍
        lib.removeBook("ISBN001");
        System.out.println("删除后剩余书籍：");
        for (Book b : lib.getAllBooks()) {
            System.out.println(b);
        }

        // 测试删除不存在的书
        try {
            lib.removeBook("ISBN999");
        } catch (NoSuchElementException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }
    }
}