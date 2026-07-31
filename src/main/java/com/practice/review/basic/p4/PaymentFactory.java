package com.practice.review.basic.p4;

public class PaymentFactory {
    public static Payment getPayment(String type) {
        if ("wechat".equals(type)) {
            return new WeChatPay();
        } else if ("alipay".equals(type)) {
            return new AliPay();
        } else {
            throw new IllegalArgumentException("Invalid payment type：" + type);
        }
    }

    public static void main(String[] args) {
        Payment payment1 = PaymentFactory.getPayment("wechat");
        Payment payment2 = PaymentFactory.getPayment("alipay");

        payment1.pay(100);
        payment2.pay(100);
    }
}


// 题目：定义 Payment 接口，包含 void pay(double amount) 方法。
//1. 创建两个实现类：
//◦ WeChatPay：打印“微信支付：XX 元（手续费 0.1%）”。
//◦ Alipay：打印“支付宝支付：XX 元（无手续费）”。
//2. 创建一个 PaymentFactory 类，包含静态方法 public static Payment getPayment(String type)：
//◦ 传入 "wechat" 返回 WeChatPay 实例。
//◦ 传入 "alipay" 返回 Alipay 实例。
//◦ 传入其他抛 IllegalArgumentException。
//3. 在 main 中，利用多态调用 payment.pay(100)，分别测试两种支付方式。
