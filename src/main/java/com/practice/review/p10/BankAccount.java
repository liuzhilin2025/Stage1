package com.practice.review.p10;

public class BankAccount {

    private String accountID;
    private double balance;
    private String password;

    public BankAccount(String accountID, double balance, String password) {
        this.accountID = accountID;
        this.balance = balance;
        this.password = password;
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("存款金额必须大于等于0！");
        }
        balance += amount;
        System.out.println("存款成功！当前余额：（" + balance + "元）。");

    }

    public void withdraw(double amount, String inputPwd) throws IllegalArgumentException {
        if (!inputPwd.equals(password)) {
            throw new IllegalArgumentException("密码错误，请重新输入！");
        }
        System.out.println("密码正确！");

        if (balance < amount) {
            throw new IllegalArgumentException("您的余额不足！");
        }
        balance -= amount;
        System.out.println("取款成功！当前余额：（" + balance + "元）。");
    }

    public static void main(String[] args) {
        BankAccount ba1 = new BankAccount("ACC001", 1000, "123456");
        BankAccount ba2 = new BankAccount("ACC002", 100, "123456");
        BankAccount ba3 = new BankAccount("ACC003", 5000, "12345678");
        BankAccount ba4 = new BankAccount("ACC004", 3000, "12345678");

        try {
            ba1.deposit(100);
        } catch (IllegalArgumentException e) {
            System.out.println("ba1存款失败：" + e.getMessage());
        }
        try {
            ba1.withdraw(500, "123");
        } catch (IllegalArgumentException e) {
            System.out.println("ba1取款失败：" + e.getMessage());
        }
        try {
            ba2.withdraw(200, "123456");
        } catch (IllegalArgumentException e) {
            System.out.println("ba2取款失败：" + e.getMessage());
        }
        try {
            ba3.withdraw(1000, "12345678");
        } catch (IllegalArgumentException e) {
            System.out.println("ba3取款失败：" + e.getMessage());
        }
        try {
            ba4.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("ba4存款失败：" + e.getMessage());
        }
    }

}


//  题目：创建一个 BankAccount 类，包含：
// private String accountId（账户号，自动生成，比如 "ACC001"）
// private double balance（余额）
// private String password（密码）
//要求：
// 1. 提供 deposit(double amount) 方法：金额必须大于 0，否则抛出 IllegalArgumentException。
// 2. 提供 withdraw(double amount, String inputPwd) 方法：
// 先校验密码，错误抛出 IllegalArgumentException。
// 再校验余额是否足够，不足抛出 IllegalArgumentException。
// 3. 在 main 中演示：创建账户，依次测试存款成功、取款密码错误、取款余额不足、取款成功四种情况，每种情况都用 try-catch 捕获异常并打印友好提示。



