package com.practice.week3.ComparatorTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + "（" + age + "岁）";
    }

    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();
        persons.add(new Person("张三", 20));
        persons.add(new Person("张三", 24));
        persons.add(new Person("李四", 18));
        persons.add(new Person("王五", 26));
        persons.add(new Person("赵六", 30));
        persons.add(new Person("秦七", 45));

        Collections.sort(persons, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                int nameCompare = p1.getName().compareTo(p2.getName());
                if (nameCompare != 0) {
                    return nameCompare; // 姓名不同，按姓名升序
                }
                return p2.getAge() - p1.getAge();
            }
        });
        for (Person person : persons) {
            System.out.println(person);
        }
    }
}
