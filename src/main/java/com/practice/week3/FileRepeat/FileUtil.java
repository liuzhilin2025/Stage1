package com.practice.week3.FileRepeat;

import java.io.*;
import java.util.*;

public class FileUtil {
    public static void main(String[] args) {
        File file1 = new File("list1.txt");
        File file2 = new File("list2.txt");

        Set<String> list = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file1))) {
            String line;
            while ((line = br.readLine()) != null) {
                String name = line.trim();
                list.add(name);
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件 [" + file1 + "] 未找到");
        } catch (IOException e) {
            System.out.println("文件读取失败：" + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file2))) {
            String line;
            while ((line = br.readLine()) != null) {
                String name = line.trim();
                list.add(name);
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件 [" + file2 + "] 未找到");
        } catch (IOException e) {
            System.out.println("文件读取失败：" + e.getMessage());
        }
        List<String> result = new ArrayList<>(list);
        Collections.sort(result);
        System.out.println("打印合并后的总人数（去重后）：" + result.size());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("merged.txt"))) {
            for (String name : result) {
                bw.write(name);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("文件写入失败：" + e.getMessage());
        }
    }
}

