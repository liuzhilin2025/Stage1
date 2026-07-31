package com.practice.week3.ProductTest;

import java.time.LocalDate;

public class Product {
    private String id;
    private String name;
    private int quantity;
    private LocalDate entryDate;  // 入库时间

    public Product(String id, String name, int quantity, LocalDate entryDate) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.entryDate = entryDate;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", entryDate=" + entryDate +
                '}';
    }
}
