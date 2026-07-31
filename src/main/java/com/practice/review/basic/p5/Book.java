package com.practice.review.basic.p5;

import java.util.Objects;

public class Book {
    // 属性（按题目要求）
    private String title;   // 标题
    private String author;  // 作者
    private String isbn;    // 唯一编号
    private double price;   // 价格

    // 构造方法
    public Book(String title, String author, String isbn, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
    }

    // ----- Getter 和 Setter -----
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // ----- 为了方便打印输出，重写 toString -----
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", price=" + price +
                '}';
    }

    // ----- 重写 equals 和 hashCode（推荐，虽然本题用 String 作为 Map 的键，但好习惯）-----
    // 以 isbn 作为唯一业务标识，如果两个书的 isbn 相同，则视为同一本书
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}