package com.practice.review.basic.p6;

import java.util.ArrayList;
import java.util.List;

public class ShapeUtils {

    public static <T extends Shape> double totalArea(List<T> shapes) {
        double sum = 0.0;
        for (T shape : shapes) {
            sum += shape.area();
        }
        return sum;
    }

    public static void main(String[] args) {
        // 创建不同的形状对象
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 8.0);

        // 放入列表（注意：List<Shape> 可以容纳任何 Shape 子类）
        List<Shape> shapes = new ArrayList<>();
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(triangle);

        // 调用泛型方法计算总面积
        double total = ShapeUtils.totalArea(shapes);

        // 打印每个形状的信息和总面积
        System.out.println("所有形状：");
        for (Shape s : shapes) {
            System.out.println(s);
        }
        System.out.printf("总面积：%.2f\n", total);
    }
}
