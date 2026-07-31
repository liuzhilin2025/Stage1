package com.practice.review.basic.p9;

import java.util.*;

public class wordCounter {
    public static Map<String, Integer> countWords(String text) {

        if (text == null || text.trim().isEmpty()) {
            return new LinkedHashMap<>();
        }

        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9 ]", "");
        String[] words = cleaned.split("\\s+");

        // 统计词频
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
            }
        }

        // 转换为List进行排序
        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(frequencyMap.entrySet());
        Collections.sort(sortedList, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : sortedList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    public static void main(String[] args) {
        System.out.println("源文本为：");
        String text = "Hello world! Hello Java, Java is great.";
        System.out.println(text);
        System.out.println("--- 统计每个单词出现的次数 ---");
        Map<String, Integer> result = countWords(text);
        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}


// 给定一个字符串（或从文件读取），如 "Hello world! Hello Java, Java is great."。
//• 忽略大小写（全部转小写），忽略标点符号（仅保留字母和数字）。
//• 使用 Map<String, Integer> 统计每个单词的次数。
//• 最终按出现次数降序输出，次数相同的按单词字母顺序升序。
//• 输出格式为：word : count，每行一个。
//提示：使用 String.split 分割；用 TreeMap 或 HashMap + Collections.sort 排序；排序时比较 Map.Entry。