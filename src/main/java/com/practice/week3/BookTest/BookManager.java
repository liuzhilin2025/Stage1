package com.practice.week3.BookTest;

import java.util.ArrayList;

public class BookManager {

    public static Book findBookAuthor(ArrayList<Book> books, String author) {
        for (Book book : books) {
            if (author.equals(book.getAuthor())) {
                System.out.println("找到作者为 " + author + " 的书籍：" + book.getTitle());
                return book;
            }
        }
        System.out.println("未找到作者为 " + author + " 的书籍");
        return null;
    }

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book("B001", "《朝花夕拾》", "鲁迅"));
        books.add(new Book("B002", "《狂人日记》", "鲁迅"));
        books.add(new Book("B003", "《战争与和平》", "列夫·托尔斯泰"));
        books.add(new Book("B004", "《巴黎圣母院》", "雨果"));
        books.add(new Book("B005", "《人类群星闪耀时》", "茨威格"));

        Book found1 = findBookAuthor(books, "鲁迅");
        Book found2 = findBookAuthor(books, "周树人");

    }
}
