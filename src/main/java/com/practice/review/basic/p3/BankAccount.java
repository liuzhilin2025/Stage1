package com.practice.review.basic.p3;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "owner='" + owner + '\'' +
                ", balance=" + balance +
                '}';
    }

    public void transfer(BankAccount target, double amount) throws InsufficientBalanceException {
        // ★ 断言：我赌金额一定大于 0，如果小于等于 0，说明调用者代码有 Bug
        assert amount > 0 : "转账金额必须大于 0，实际传入：" + amount;

        // ★ 异常：余额不足是业务上可能发生的正常情况，必须用 Exception 处理
        if (this.balance < amount) {
            throw new InsufficientBalanceException("余额不足！当前余额：" + this.balance);
        }

        // 正常转账逻辑
        this.balance -= amount;
        target.balance += amount;
    }
}
