package com.practice.week3.ProductTest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Manager {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("T001", "洁柔卫生巾", 5000, LocalDate.parse("2026-01-01")));
        products.add(new Product("T002", "李佳琦代言眉笔", 79, LocalDate.parse("2026-03-04")));
        products.add(new Product("T003", "华为 Nova9 智能手机", 199, LocalDate.parse("2025-04-27")));
        products.add(new Product("T004", "芙丽芳丝氨基酸洗面奶", 599, LocalDate.parse("2025-06-30")));
        products.add(new Product("T005", "《共产党宣言》", 100, LocalDate.parse("2026-02-14")));
        products.add(new Product("T006", "海飞丝男士洗发露", 29, LocalDate.parse("2025-10-02")));
        products.add(new Product("T007", "防蓝光眼镜", 57, LocalDate.parse("2024-02-11")));
        products.add(new Product("T008", "遮阳帽", 100, LocalDate.parse("2025-03-24")));
        products.add(new Product("T009", "iPhone 18", 0, LocalDate.parse("2026-07-14")));
        products.add(new Product("T010", "乐事薯片 原味", 99, LocalDate.parse("2026-06-09")));

        Collections.sort(products, (p1,p2) -> p2.getQuantity() - p1.getQuantity());
        for (Product p : products) {
            System.out.println(p);
        }

        LocalDate.of(2026, 1, 1); // 创建日期
        System.out.println("=== 入库时间在2026年1月1日之后的商品 ===");
        int sum = 0;
        for (Product p : products) {
            if (p.getEntryDate().isAfter(LocalDate.of(2026, 1, 1)) || p.getEntryDate().isEqual(LocalDate.of(2026, 1, 1))) {
                    System.out.println("商品名称：" + p.getName() + "  库存数量：" + p.getQuantity());
            }
            sum += p.getQuantity();
        }
        System.out.println("总库存数量：" + sum);
    }
}
