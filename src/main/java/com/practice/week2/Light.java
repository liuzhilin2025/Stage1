package com.practice.week2;

public class Light extends Device{
    protected int brightness;

    public Light(String name, double power, int brightness) {
        super(name, power);
        this.brightness = brightness;
    }

    public int getBrightness() {
        return brightness;
    }

    @Override
    public void work() {
        System.out.println(name + "正在照明...");
    }


}
