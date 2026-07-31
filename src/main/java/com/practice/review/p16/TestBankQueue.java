package com.practice.review.p16;

import java.util.ArrayList;

public class TestBankQueue {
    public static void main(String[] args) {
        BankQueue queue = new BankQueue(new ArrayList<>());

        // 1. 三个人排队
        queue.addCustomer(new Customer("张三"));
        queue.addCustomer(new Customer("李四"));
        queue.addCustomer(new Customer("王五"));

        // 2. 查看当前队列
        queue.printQueue();

        // 3. 服务一个人（从队首移除）
        queue.serveCustomer();

        // 4. 再次查看队列
        queue.printQueue();

        // 5. 再服务一个人
        queue.serveCustomer();

        // 6. 再服务一个人
        queue.serveCustomer();

        // 7. 队列为空时再服务一次
        queue.serveCustomer();
    }
}