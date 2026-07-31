package com.practice.review.basic.p4;


public class WeChatPay implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("微信支付：" + amount * 1.001 + " 元（手续费0.1%）");
    }
}
