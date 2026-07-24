package com.practice.review.p3;

public class User extends Register {

    public User(String username, String password) {
        super(username, password);
    }

    @Override
    public void register() throws RegisterException {
        if (username == null || username.length() < 3) {
            throw new RegisterException("用户名长度至少为3。");
        }

        if (password == null || password.length() < 6) {
            throw new RegisterException("密码长度至少为6。");
        }
        System.out.println("恭喜你，" + username + "，注册成功！");
    }
}
