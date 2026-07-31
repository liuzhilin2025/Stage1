package com.practice.review.p15;

import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<Item> items = new ArrayList<>();

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }
    public void addItem(Item item) {
        // 防止重复添加（用 equals 比较名字）
        for (Item existing : items) {
            if (existing.getName().equals(item.getName())) {
                System.out.println("⚠️ " + item.getName() + " 已在购物车中，不重复添加。");
                return;
            }
        }
        items.add(item);
        System.out.println("✅ 已添加商品：" + item.getName());
    }

    public void removeItem(String name) {
        for (int i = 0; i < items.size(); i++) {
                if (items.get(i).getName().equals(name)) {
                    System.out.println("\n已从购物车中移除商品：" + items.get(i).getName());
                    items.remove(i);
                    return;
                }
            }
        System.out.println("❌ 未找到商品：" + name);
    }

    public double getTotal() {
        double sum = 0;
        for (Item item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    // 4. 打印购物车所有商品
    public void printCart() {
        if (items.isEmpty()) {
            System.out.println("🛒 购物车是空的。");
            return;
        }
        System.out.println("\n=== 当前购物车 ===");
        for (Item item : items) {
            System.out.println("  " + item);
        }
        System.out.println("总价：￥" + getTotal());
    }

}


// 题目：模拟一个简单的购物车。
//1. 创建 Item 类：包含 String name 和 double price。
//2. 创建 ShoppingCart 类：
//◦ 使用 ArrayList<Item> 存储商品。
//◦ 提供 addItem(Item item)、removeItem(String name)（按名字删）。
//◦ 提供 getTotal() 计算总价。
//3. 在 main 中测试：
//◦ 添加 3 件商品。
//◦ 删除其中一件。
//◦ 打印当前购物车所有商品和总价。

// Item 类：就是两个属性的简单 JavaBean（带构造方法和 Getter）。
//2. ShoppingCart 类：
//◦ 属性：ArrayList<Item> items。
//◦ add：items.add(item)。
//◦ remove：遍历 items，如果名字匹配，items.remove(i) 并 return。
//◦ getTotal：遍历累加 item.getPrice()。
//3. 测试类：创建 ShoppingCart 对象，调用方法即可。