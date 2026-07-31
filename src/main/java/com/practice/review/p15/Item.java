package com.practice.review.p15;

public class Item {

    protected String name;
    protected double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}






//题目：模拟一个简单的购物车。
//1. 创建 Item 类：包含 String name 和 double price。
//2. 创建 ShoppingCart 类：
//◦ 使用 ArrayList<Item> 存储商品。
//◦ 提供 addItem(Item item)、removeItem(String name)（按名字删）。
//◦ 提供 getTotal() 计算总价。
//3. 在 main 中测试：
//◦ 添加 3 件商品。
//◦ 删除其中一件。
//◦ 打印当前购物车所有商品和总价。