package com.practice.project.taskManager;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {
    private static final String FILE_PATH = "tasks.txt";
    public static ArrayList<Task> loadFromFile() {
        ArrayList<Task> tasks = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("首次启动，未发现历史数据文件，已创建任务列表");
            return tasks;
        }


        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    String id = parts[0];
                    String title = parts[1];
                    String description = parts[2];
                    String priority = parts[3];
                    String status = parts[4];
                    String deadline = parts[5];
                    String createdAt = parts[6];
                    Task t = new Task(id, title, description, priority, status, deadline, createdAt);
                    tasks.add(t);
                }
            }
            System.out.println("已成功加载" + tasks.size() + "条数据。");
        } catch (IOException e) {
            System.out.println("文件加载失败：" + e.getMessage());
        }
        return tasks;
    }

    public static void saveToFile(ArrayList<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Task t : tasks) {
                String line = t.getId() + "," + t.getTitle() + "," + t.getDescription() + "," + t.getPriority() + "," + t.getStatus() + "," + t.getDeadline() + "," + t.getCreatedAt();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("数据已保存。");
        } catch (IOException e) {
            System.out.println("文件保存失败：" + e.getMessage());
        }
    }
}
