package com.practice.week3.FrequencyWordTest;

import java.util.*;

public class WordUtil {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> word = new HashMap<>();
        for (String Word : words) {
            word.put(Word, word.getOrDefault(Word, 0) + 1);
        }

        List<Map.Entry<String, Integer>> entry = new ArrayList<>(word.entrySet());
        Collections.sort(entry, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        for (Map.Entry<String, Integer> entryList : entry) {
            System.out.println(entryList.getKey() + " : " + entryList.getValue());
        }
    }
}
