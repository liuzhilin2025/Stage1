package com.practice.review.p14;

public class StringTest {
    public static String compressString(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }

        StringBuilder compressed = new StringBuilder();  // StringBuilder 是可变的，适合频繁拼接
        int i = 0;

        //  遍历字符串
        while (i < str.length()) {
            char currentChar = str.charAt(i);
            int count = 0;

            while (i < str.length() && str.charAt(i) == currentChar) {  // charAt() 索引字符
                count++;
                i++;
            }
            compressed.append(currentChar);
            compressed.append(count);

            if (compressed.length() >= str.length()) {
                return str;
            }
        }
        return compressed.toString();
    }

    public static void main(String[] args) {
        // 测试用例
        System.out.println(compressString("aabcccccaaa")); // a2b1c5a3
        System.out.println(compressString("abc"));        // abc（因为 a1b1c1 比原串长，返回原串）
        System.out.println(compressString("a"));          // a
        System.out.println(compressString(""));           // （空字符串）
        System.out.println(compressString("aaaaa"));      // a5（5 < 5? 这里长度相等，返回原串）
    }
}
//题目：编写一个方法 String compressString(String str)，实现简单的字符串压缩。
//规则：
//• 如果字符串中某个字符连续出现，压缩成“字符 + 出现次数”。
//• 如果压缩后的字符串长度不小于原字符串，则返回原字符串。
//示例：
//• "aabcccccaaa" → "a2b1c5a3"
//• "abc" → "abc"（因为压缩后 "a1b1c1" 比原字符串长，所以返回原串）