package com.practice.week3.AreaCalculater;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Circle(10));
        shapes.add(new Rectangle(4, 5));
        shapes.add(new Rectangle(3, 8));

        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }
}
