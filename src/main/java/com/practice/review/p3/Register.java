package com.practice.review.p3;

public abstract class Register {
    protected String username;
    protected String password;

    public Register(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public abstract void register () throws RegisterException;
}
