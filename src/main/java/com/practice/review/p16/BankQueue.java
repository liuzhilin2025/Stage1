package com.practice.review.p16;

import com.practice.review.p15.Item;

import java.util.ArrayList;

public class BankQueue {
    private ArrayList<Customer> customers = new ArrayList<>();

    public BankQueue(ArrayList<Customer> customers) {
        this.customers = new ArrayList<>();
    }

    public void addCustomer(Customer c) {
        for (Customer existing : customers) {
            if (existing.getName().equals(c.getName())) {
                System.out.println(c.getName() + "已在排队队列中，请勿重复排队！");
                return;
            }
        }
        customers.add(c);
        System.out.println(c.getName() + "已开始排队");
    }

    public Customer serveCustomer() {
       if (customers.isEmpty()) {
           System.out.println("📭 当前无人排队。");
           return null;
       }
        // ★ 取出第 0 个（最早排队的） ★
        Customer served = customers.remove(0);
        System.out.println("🛎️ 正在服务：" + served.getName());
        return served;
    }

    public int getQueueSize() {
        return customers.size();
    }

    // 4. 打印当前排队列表
    public void printQueue() {
        if (customers.isEmpty()) {
            System.out.println("📭 当前队列为空。");
            return;
        }
        System.out.println("\n=== 当前排队列表（共 " + getQueueSize() + " 人） ===");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + customers.get(i).getName());
        }
    }
}











//创建一个 Customer 类，只有 String name 属性。
//2. 创建一个 BankQueue 类：
//◦ 使用 ArrayList<Customer> 存储排队的人。
//◦ 实现 addCustomer(Customer c)（排到队尾）。
//◦ 实现 serveCustomer()（从队首移除，并返回被服务的客户，如果没人返回 null）。
//◦ 实现 getQueueSize()（获取当前排队人数）。
//3. 在 main 中演示：
//◦ 张三、李四、王五依次排队。
//◦ 服务一个人（打印“正在服务张三”）。
//◦ 查看当前剩余人数。