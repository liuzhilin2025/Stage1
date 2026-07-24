package com.practice.review.p11;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;



public class FileUtil {
    private static final String FILE_PATH = "scores.txt";

    public static void loadFile() {
        File file = new File(FILE_PATH);
        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                scores.add(Integer.parseInt(line));
            }
            int sum = 0;
            int a = scores.size();
            int max = Integer.MAX_VALUE;
            int min = Integer.MIN_VALUE;
            for (int i = 0; i < scores.size(); i++) {
                int num = scores.get(i);
                sum += num;
                max = Collections.max(scores);
                min = Collections.min(scores);
            }
            double average = (double)sum / a;
            System.out.println("总分是：" + sum);
            System.out.println("平均分是：" + average);
            System.out.println("最高分是：" + max);
            System.out.println("最低分是：" + min);


        } catch (FileNotFoundException e) {
            System.out.println("评分文件未找到，请检查路径" + FILE_PATH);
        } catch (IOException e) {
            System.out.println("文件加载失败：" + e.getMessage());
        }
    }

    public static void main(String[] args) {
        loadFile();

    }
}


// 要求：
// 1. 使用 BufferedReader 读取文件中的分数，存入 ArrayList<Integer>。
// 2. 计算并打印：
// 总分
// 平均分（保留两位小数）
// 最高分
// 最低分
// 3. 如果文件不存在，捕获 FileNotFoundException 并提示“评分文件未找到，请检查路径”。