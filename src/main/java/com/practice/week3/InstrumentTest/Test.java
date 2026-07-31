package com.practice.week3.InstrumentTest;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Piano p = new Piano();
        Guitar g = new Guitar();

        List<Playable> instruments = new ArrayList<>();
        instruments.add(p);
        instruments.add(g);

        for (Playable instrument : instruments) {
            instrument.play();
        }
    }
}
