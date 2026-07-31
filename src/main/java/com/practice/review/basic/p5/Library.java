package com.practice.review.basic.p5;

import java.util.*;

public class Library {
    private Map<String, Book> books;  // 键为 isbn

    // 无参构造，初始化空集合
    public Library() {
        this.books = new HashMap<>();
    }

    // 添加书籍（用 isbn 作为唯一键）
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("书籍对象不能为 null");
        }
        String isbn = book.getIsbn();
        if (books.containsKey(isbn)) {
            throw new IllegalArgumentException("该书籍已存在，ISBN：" + isbn);
        }
        books.put(isbn, book);
        System.out.println("已添加书籍：" + book.getTitle());
    }

    // 删除书籍（按 isbn）
    public void removeBook(String isbn) {
        if (!books.containsKey(isbn)) {
            throw new NoSuchElementException("该书籍不存在，ISBN：" + isbn);
        }
        Book removed = books.remove(isbn);
        System.out.println("已删除书籍：" + removed.getTitle());
    }

    // 根据作者查找（返回匹配的书籍列表）
    public List<Book> findByAuthor(String author) {
        if (author == null) {
            return Collections.emptyList();
        }
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (author.equals(book.getAuthor())) {  // 避免 NPE
                result.add(book);
            }
        }
        return result;
    }

    // 根据标题模糊查找（返回匹配的书籍列表）
    public List<Book> findByTitle(String title) {
        if (title == null || title.isEmpty()) {
            return Collections.emptyList();
        }
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    // 可选：获取所有书籍（供测试用）
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }
}