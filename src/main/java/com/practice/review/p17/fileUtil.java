package com.practice.review.p17;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class fileUtil {
    private static final String FILE_PATH_1 = "input.txt";
    private static final String FILE_PATH_2 = "output.txt";

    public static Map<Character, Integer> loadFromFile() {
        Map<Character, Integer> wordcounter = new HashMap<>();
        File file1 = new File(FILE_PATH_1);

        try (BufferedReader br = new BufferedReader(new FileReader(file1))) {
            String line;
            while ((line = br.readLine()) != null) {
                String str = line.replaceAll(" ", "").toLowerCase();
                for (char c : str.toCharArray()) {
                    if (Character.isLetter(c)) {
                        wordcounter.put(c, wordcounter.getOrDefault(c, 0) + 1);
                    }
                }

            }
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + FILE_PATH_1);
        }
        catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
        return wordcounter;
    }

    public static void saveToFile(List<Map.Entry<Character, Integer>> sortedList) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH_2))) {
            for (Map.Entry<Character, Integer> entry : sortedList) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
            System.out.println("数据已保存。");
        } catch (IOException e) {
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }
}
