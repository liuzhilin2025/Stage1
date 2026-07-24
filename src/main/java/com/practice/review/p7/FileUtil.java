package com.practice.review.p7;

import java.io.*;


public class FileUtil {
    private static final String FILE_PATH = "names.txt";

    public static void LoadFile() {
        File file = new File(FILE_PATH);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (FileNotFoundException e) {
            System.out.println("文件不见了，请检查路径：" + FILE_PATH);
        } catch (IOException e) {
            System.out.println("文件加载失败：" + e.getMessage());
        }

        }

        public static void main(String[] args) {
        LoadFile();
        }
    }


// 题目：在 src/main/resources 目录下新建一个 names.txt 文件，里面写上几行名字（比如 张三、李四）。
// 编写代码，使用 try-with-resources（禁止写 finally） 读取该文件，并逐行打印到控制台。
// 额外要求：如果文件找不到，必须捕获 FileNotFoundException，并提示“文件不见了，请检查路径”，程序不能崩溃。