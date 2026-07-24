package com.practice.review.p1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class Review1 {
    // ★ 创建日志对象（每个类固定写法）★
    private static final Logger log = LoggerFactory.getLogger(Review1.class);

    public static void main(String[] args) {
        String str = "aabbbccccdd";
        Map<Character, Integer> map = new HashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // ★ 使用 log.info 打印信息（取代 System.out.println）★
        log.info("字符统计结果：{}", map);
    }
}