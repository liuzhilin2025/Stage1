package com.practice.review.p18;

import java.io.*;
import java.util.*;

public class TestManager {
    public static void main(String[] args) {
        // 1. 容器定义
        Map<String, String> studentMap = new HashMap<>();
        Map<String, String> courseMap = new HashMap<>();
        Map<String, List<String>> studentCoursesMap = new HashMap<>();

        // 2. 读取学生
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) studentMap.put(parts[0].trim(), parts[1].trim());
            }
        } catch (IOException e) {
            System.out.println("学生文件读取失败");
        }

        // 3. 读取课程
        try (BufferedReader br = new BufferedReader(new FileReader("courses.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) courseMap.put(parts[0].trim(), parts[1].trim());
            }
        } catch (IOException e) {
            System.out.println("课程文件读取失败");
        }

        // 4. 读取选课关系（核心分组）
        try (BufferedReader br = new BufferedReader(new FileReader("enrollments.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String studentId = parts[0].trim();
                    String courseId = parts[1].trim();
                    String courseName = courseMap.get(courseId);
                    if (courseName == null) continue;

                    List<String> courses = studentCoursesMap.get(studentId);
                    if (courses == null) {
                        courses = new ArrayList<>();
                        studentCoursesMap.put(studentId, courses); // 建了学号和空列表
                    }
                    courses.add(courseName);  // 往空列表中加入课程名
                }
            }
        } catch (IOException e) {
            System.out.println("选课文件读取失败");
        }

        // 5. 打印选课清单
        System.out.println("=== 学生选课清单 ===");
        for (Map.Entry<String, List<String>> entry : studentCoursesMap.entrySet()) { //hashmap转换成集合
            String studentId = entry.getKey();
            String studentName = studentMap.get(studentId);
            System.out.println(studentName + "（" + studentId + "）选了：" + entry.getValue());
        }

        // 6. 统计课程热度
        Map<String, Integer> courseCountMap = new HashMap<>();
        for (List<String> courseList : studentCoursesMap.values()) {
            for (String course : courseList) {
                courseCountMap.put(course, courseCountMap.getOrDefault(course, 0) + 1);
            }
        }

        // 7. 排序并打印热度排名
        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(courseCountMap.entrySet());
        Collections.sort(sortedList, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        System.out.println("\n=== 课程热度排名 ===");
        for (Map.Entry<String, Integer> entry : sortedList) {
            System.out.println(entry.getKey() + "：" + entry.getValue() + "人");
        }
    }
}