package com.practice.week3.FilterTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class printFilter {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("张三", "技术部", 6000, 28));
        employees.add(new Employee("李四", "销售部", 4000, 30));
        employees.add(new Employee("王五", "技术部", 5000, 25));
        employees.add(new Employee("赵六", "销售部", 3000, 22));
        employees.add(new Employee("孙七", "技术部", 7000, 27));
        employees.add(new Employee("周八", "销售部", 6000, 24));
        employees.add(new Employee("吴九", "技术部", 8000, 29));
        employees.add(new Employee("郑十", "销售部", 9000, 36));
        employees.add(new Employee("小十", "技术部", 12000, 31));

        Filter salaryFilter = new Filter() {
            @Override
            public boolean test(Employee e) {
                return e.getSalary() > 5000;
            }
        };

        Comparator<Employee> salaryDescComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return Double.compare(o2.getSalary(), o1.getSalary());
            }
        };

        Filter ageFilter = new Filter() {
            @Override
            public boolean test(Employee e) {
                return e.getAge() >= 25 && e.getAge() <=35;
            }
        };

        Comparator<Employee> ageDescComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o2.getAge() - o1.getAge();
            }
        };

        Filter departmentFilter = new Filter() {
            @Override
            public boolean test(Employee e) {
                return e.getDepartment().equals("技术部");
            }
        };

        System.out.println("=== 筛选薪资大于5000的员工 ===");
        List<Employee> result1 = filterAndSort(employees, salaryFilter, salaryDescComparator);
        for (Employee e : result1) {
            System.out.println(e);
        }

        System.out.println("\n=== 筛选年龄在25到35的员工 ===");
        List<Employee> result2 = filterAndSort(employees, ageFilter, ageDescComparator);
        for (Employee e : result2) {
            System.out.println(e);
        }

        System.out.println("\n=== 筛选技术部员工 ===");
        List<Employee> result3 = filterAndSort(employees, departmentFilter, salaryDescComparator);
        for (Employee e : result3) {
            System.out.println(e);
        }
    }

    public static List<Employee> filterAndSort(List<Employee> list, Filter filter, Comparator<Employee> comparator) {
        List<Employee> filtered = new ArrayList<>();
        for (Employee e : list) {
            if (filter.test(e)) {
                filtered.add(e);
            }
        }
        Collections.sort(filtered, comparator);
        return filtered;
    }
}



// 要求：
//1. 创建 Employee 类，包含 String name、String department（部门）、double salary（薪资）、int age（年龄）。
//2. 定义接口 Filter，包含方法 boolean test(Employee e)。
//3. 在 main 中创建一个 ArrayList<Employee>，添加 5 个员工（部门、薪资、年龄随意）。
//4. 用匿名内部类分别创建以下筛选器：
//◦ salaryFilter：筛选薪资大于 5000 的员工。
//◦ ageFilter：筛选年龄在 25 到 35 之间的员工（包含边界值）。
//◦ departmentFilter：筛选指定部门的员工（比如“技术部”）。
//5. 分别测试三个筛选器，打印筛选结果。
//6. （进阶）：创建一个 CompositeFilter，接收一个 Filter 列表，同时应用所有条件（即同时满足薪资 > 5000 且年龄在 25 到 35 之间）。