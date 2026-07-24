package com.practice.day12;

public abstract class Airplane {
    protected String name;

    public Airplane(String name) {
        this.name = name;
    }

    public void addOil() {
        System.out.println(name + "正在加入航空燃油...");
    }

    public abstract void Fire();
}
