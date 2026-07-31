package com.practice.review.p16;

public class Customer {
    protected String name;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                '}';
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