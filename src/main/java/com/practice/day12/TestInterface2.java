package com.practice.day12;

public class TestInterface2 {
    public static void main(String[] args) {
        Airplane a1 = new Helicopter("阿帕奇武装直升机");
        Airplane a2 = new FighterPlane("疣猪攻击机");
        Airplane a3 = new StrategicBomber("B2轰炸机");

        a1.addOil();
        a2.addOil();
        a3.addOil();

        Flyable f1 = new Helicopter("鹞式战机");
        Flyable f2 = new FighterPlane("F-14鬼怪");
        Flyable f3 = new StrategicBomber("B-1B枪骑兵");

        f1.fly();
        f2.fly();
        f3.fly();

        a1.Fire();
        a2.Fire();
        a3.Fire();

        Flyable[] fleet = { new Helicopter("阿帕奇"), new FighterPlane("F-16"), new StrategicBomber("B-2") };
        for (Flyable f : fleet) {
            f.fly();
        }
    }
}
