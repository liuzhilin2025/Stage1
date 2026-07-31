package com.practice.review.p17;

import java.util.*;

public class testManager {

    public static void main(String[] args) {
        // 1. 读取并统计
        Map<Character, Integer> wordcounter = fileUtil.loadFromFile();

        // 2. 将 Map 转为 List<Entry> 以便排序
        List<Map.Entry<Character, Integer>> list = new ArrayList<>(wordcounter.entrySet());

        // 3. 按次数降序排序
        Collections.sort(list, new Comparator<Map.Entry<Character, Integer>>() {
            @Override
            public int compare(Map.Entry<Character, Integer> o1, Map.Entry<Character, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue()); // 降序
            }
        });

        // 4. 打印到控制台（调试用）
        System.out.println("=== 字符统计结果（降序） ===");
        for (Map.Entry<Character, Integer> entry : list) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

        // 5. 保存到文件
        fileUtil.saveToFile(list);
    }
}