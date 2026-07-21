package com.practice.week2;

public class AirConditioner extends Device{
    private double temp;

    public AirConditioner(String name, double power, double temp) {
        super(name, power);
        this.temp = temp;
    }

    public double getTemp() {
        return temp;
    }

    @Override
    public void work() {
        System.out.println(name + "正在制冷...");
    }


}
