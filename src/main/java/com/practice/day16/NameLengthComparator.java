package com.practice.day16;

import java.util.Comparator;

/**
 * 外部比较器：按姓名长度排序（短的在前，长的在后）
 */
public class NameLengthComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        // 比较两个学生的姓名长度
        int len1 = s1.getName().length();
        int len2 = s2.getName().length();
        // 如果长度一样，可以再按姓名字典排序（这里偷懒直接返回长度差）

        return len1 - len2;
    }
}
