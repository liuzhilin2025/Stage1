package com.practice.day17;

import java.io.*;
import java.util.HashMap;
import java.util.Hashtable;

/**
 * 文件工具类：专门负责电话本的持久化（存/取）
 */
public class FileUtil {
    private static final String FILE_PATH = "phonebook.txt";

    /**
     * 从文件加载数据到 HashMap
     * 文件格式：每行一个联系人，格式为 "姓名,电话号码"
     */
    public static  HashMap<String, String> loadFromFile() {
        HashMap<String, String> contacts = new HashMap<>();
        File file = new File(FILE_PATH);

        // 如果文件不存在，直接返回空的HashMap（不报错）
        if (!file.exists()) {
            System.out.println("首次启动，未发现历史数据文件，已创建空电话本。");
            return contacts;
        }

        // 核心：try-with-resources(自动关闭流，防内存泄露)
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 跳过空行
                if (line.trim().isEmpty()) continue;

                // 按逗号分割：张三，13800138001
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String phone = parts[1].trim();
                    contacts.put(name, phone);
                }
            }
            System.out.println("成功加载" + contacts.size() + "条联系人数据。");
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
        return contacts;
    }


    /**
     * 备份当前的数据文件（保存前调用）
     * 逻辑：如果 phonebook.txt 存在，就把它重命名为 phonebook_backup.txt
     */
    public static void backupFile() {
        // 1. 定位原始文件
        File original = new File(FILE_PATH);

        // 2. 如果原始文件根本不存在，说明是第一次启动，无需备份
        if (!original.exists()) {
            return;
        }

        // 3. 定位备份文件
        File backup = new File("phonebook_backup.txt");

        // 4. 【关键】如果旧的备份文件已经存在，先把它删掉！
        // 因为renameTo方法在Windows下遇到同名文件会失败，删掉才能保证重命名成功。
        if (backup.exists()) {
            boolean deleted = backup.delete();
            if (deleted) {
                System.out.println("已清除旧备份文件");
            }
        }

        // 5. 执行重命名（把phonebook.txt改成phonebook_backup.txt）
        boolean success = original.renameTo(backup);
        if (success) {
            System.out.println("已创建备份文件：" + backup.getName());
        } else {
            System.out.println("创建备份失败，请检查文件是否被占用！");
        }
    }

    /**
     * 将 HashMap 数据保存到文件
     */
    public static void saveToFile(HashMap<String, String> contacts) {
        //新增：保存之前备份
        backupFile();

        // 核心：try-with-resources 自动关闭文件流
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (String name : contacts.keySet()) {
                String phone = contacts.get(name);
                // 按”姓名，电话“格式写入，一行一个
                writer.write(name + "," + phone);
                writer.newLine();
            }
            System.out.println("数据已保存至" + FILE_PATH + "（共" + contacts.size() + "条）");
        } catch (IOException e) {
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }
}
