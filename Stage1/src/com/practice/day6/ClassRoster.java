package com.practice.day6;

import java.util.ArrayList;

/**
 * 班级花名册管理器
 * 知识点：ArrayList 的增删改查（CRUD）操作
 * 对比：数组（固定长度） vs ArrayList（可变长度）
 */

public class ClassRoster {
    public static void main(String[] args) {

        // 1. 创建一个ArrayList容器，专门用来存放String（字符串）类型的数据
        // 注意：<String>是泛型，表示这个列表里只能放字符串，不能放数字
        ArrayList<String> studentList = new ArrayList<>();

        // ---------- 2. 增（C：Create） ----------
        System.out.println("--- 添加学生 ---");
        studentList.add("张三");
        studentList.add("李四");
        studentList.add("王五");
        studentList.add("赵六");
        studentList.add("秦七");
        studentList.add("曼巴");
        System.out.println("当前花名册：" + studentList);  //直接打印列表，能看到[张三、李四、王五、赵六]
        System.out.println("当前总人数：" + studentList.size()); //size()获取长度

        // ---------- 3. 查（R：Retrieve） ----------
        System.out.println("\n--- 查询学生 ---");
        String firstName = studentList.get(0); //get(索引)获取第1个元素（索引从0开始）
        String secondName = studentList.get(3);
        System.out.println("第1位同学是：" + firstName);
        System.out.println("第3位同学是：" + studentList.get(2));
        System.out.println("第4位同学是：" + secondName);

        // ---------- 4. 删（D：Delete） ----------
        System.out.println("\n--- 删除学生 ---");
        studentList.remove("王五"); //方式1：按元素内容删除（删掉“王五”）
        studentList.remove(4);

        //studentList.remove(2); //方式2：按索引删除（删掉索引为2的元素）
        System.out.println("删除王五和曼巴后：" + studentList);

        // ---------- 5. 改（U：Update） ----------
        System.out.println("\n--- 修改学生 ---");
        studentList.set(1, "李承乾"); //set(索引，新值) 替换指定位置的内容
        studentList.set(0,"张飞");
        studentList.set(2,"赵匡胤");
        studentList.set(3,"秦良玉");
        System.out.println("修改后：" + studentList);

        // ---------- 6. 遍历（使用 for 循环把每个人点名） ----------
        System.out.println("\n--- 全班点名 (for循环) ---");
        for (int i = 0; i < studentList.size(); i++) {
            // 每次循环，拿到索引i对应的同学
            String name = studentList.get(i);

            if (name.equals("张飞")) {
                System.out.println("班长：张飞");
            } else {
                System.out.println("第" + (i + 1) + "位同学：" + name);
            }

        }

    }
}
