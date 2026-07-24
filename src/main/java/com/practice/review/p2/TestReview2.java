package com.practice.review.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestReview2 {
    private static final Logger log = LoggerFactory.getLogger(TestReview2.class);
    public static void main(String[] args) {
        ArrayList<Person> person = new ArrayList<>();
        Person person1 = new Person("张三", 20);
        Person person2 = new Person("李四", 18);
        Person person3 = new Person("王五", 22);

        person.add(person1);
        person.add(person2);
        person.add(person3);
        person.add(new Person("赵六", 25));

        Collections.sort(person, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return p2.getAge() - p1.getAge();
            }
        });
        log.info("--- 按年龄降序 匿名内部类 Comparator ---");
        for (Person p : person) {
            log.info("姓名：{}, 年龄：{}", p.getName(), p.getAge());
        }
    }
}
