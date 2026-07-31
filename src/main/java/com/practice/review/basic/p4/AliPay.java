package com.practice.review.basic.p4;


public class AliPay implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("支付宝支付：" + amount + " 元（无手续费）");
    }

}
