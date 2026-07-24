package com.practice.review.p3;


public class TestException {

    public static void main(String[] args) {
        Register u1 = new User("王五", "123456");
        Register u2 = new User("冯丹丹", "123");

        try {
            u1.register();
        } catch (RegisterException e) {
            System.out.println("注册终止（异常捕获）：" + e.getMessage());
        }

        try {
            u2.register();
        } catch (RegisterException e) {
            System.out.println("注册终止（捕获异常）：" + e.getMessage());
        }
    }
}
