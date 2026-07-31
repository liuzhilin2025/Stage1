package com.practice.review.p15;

public class TestShoppingCart {
    public static void main(String[] args) {
        // ★ 创建一个购物车对象 ★
        ShoppingCart cart = new ShoppingCart();

        // 添加商品
        cart.addItem(new Item("华为Mate 70", 5999));
        cart.addItem(new Item("2026世界杯官方足球", 500));
        cart.addItem(new Item("欧莱雅男士精华水", 180));

        // 打印当前购物车
        cart.printCart();

        // 删除一件商品
        cart.removeItem("华为Mate 70");

        // 再次打印购物车
        cart.printCart();

        // 尝试删除不存在的商品
        cart.removeItem("iPhone 16");
    }
}