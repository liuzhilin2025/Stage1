package com.practice.review.p5;

public class ReverseTest {
        /**
     * 翻转句子中每个单词的字符顺序，保留单词顺序
     * 例如："Hello World" -> "olleH dlroW"
     *
     * @param sentence 待处理的句子
     * @return 每个单词字符顺序翻转后的新句子；若输入为 null 或空串则原样返回
     */
    public static String reverseWords(String sentence) {
        // 边界检查：null 或空串直接返回
        if (sentence == null || sentence.isEmpty()) {
            return sentence;    // sentencen为该方法的实参
        }

        // 按空格拆分句子为单词数组
        String[] words = sentence.split(" ");   // 把sentence按空格拆分，存放在字符串的数组words里面
        StringBuilder result = new StringBuilder();   // 构造一个StringBuilder类 result  // 2. 准备一个最终结果的大盒子

        for (int i = 0; i < words.length; i++) {         // 外层循环：一个一个处理单词
            // 从后往前逐字符拼接，翻转当前单词
            StringBuilder reversed = new StringBuilder();   // 构造一个StringBuilder类 reversed // 3. 准备一个临时小盒子，用来装反转后的当前单词
            for (int j = words[i].length() - 1; j >= 0; j--) {   // 4. 内层循环：处理当前单词里的每一个字母
                reversed.append(words[i].charAt(j));                // 从最后一个字母开始往前取
            }
            result.append(reversed);                             // 再把reversed插入result

            // 非最后一个单词时追加分隔空格
            if (i != words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();   // 返回字符串
    }


    public static void main(String[] args) {
        System.out.println(reverseWords("Hello World"));
    }
}


// 题目：请编写一个方法 String reverseWords(String sentence)，输入一个英文句子，保留单词顺序，但将每个单词内部的字符顺序反转。
//要求：不能使用 StringBuffer 的 reverse() 方法一步到位。必须手动使用 StringBuilder 或字符数组处理。
//例子：
//• 输入："Hello World"
//• 输出："olleH dlroW"