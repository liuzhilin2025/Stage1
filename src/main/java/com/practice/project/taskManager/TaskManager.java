package com.practice.project.taskManager;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class TaskManager {
    private static int idCounter = 1;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {

        ArrayList<Task> tasks = FileUtil.loadFromFile();
        Scanner scanner = new Scanner(System.in);
        idCounter = tasks.size() + 1;

        for (Task t : tasks) {
            String idStr = t.getId().replace("TSK", "");
            int num = Integer.parseInt(idStr);
            if (num >= idCounter) {
                idCounter = num + 1;
            }
        }

        while (true) {
            System.out.println("\n============= 智能任务管理器 ==============");
            System.out.println("   1. 添加任务");
            System.out.println("   2. 删除任务（按ID）");
            System.out.println("   3. 修改任务状态（按ID）");
            System.out.println("   4. 查看所有任务");
            System.out.println("   5. 按截止日期排序（升序）");
            System.out.println("   6. 按优先级筛选（如：只查看 “高” 优先级）");
            System.out.println("   0. 退出系统");
            System.out.println("=========================================");
            System.out.println("请选择操作：");

            int choice = 0;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("请输入数字。");
            }
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("请输入任务标题：");
                    String title = "";
                    try {
                        title = scanner.nextLine();
                        if (title == null) {
                            throw new Exception("任务标题不能为空！");
                        }
                    } catch (Exception e) {
                        System.out.println("操作失败：" + e.getMessage());
                        break;
                    }

                    System.out.print("请输入任务描述：");
                    String description = scanner.nextLine();
                    System.out.print("请输入任务优先级：");
                    String priority = scanner.nextLine();
                    if (!priority.equals("高") && !priority.equals("中") && !priority.equals("低")) {
                        System.out.println("任务优先级只能为：高/中/低，请重新操作！");
                        break;
                    }
                    System.out.print("请输入任务状态（待办/进行中/已完成）：");
                    String status = scanner.nextLine();

                    System.out.print("请输入截止日期（格式：yyyy-MM-dd）：");
                    String deadlineInput = scanner.nextLine();
                    LocalDate deadline = null; // 先用空对象占位
                    while (deadline == null) {
                        try {
                            // ★ 核心动作：尝试把字符串解析成 LocalDate
                            // 如果格式不对，这行会抛异常
                            deadline = LocalDate.parse(deadlineInput, DATE);
                        } catch (DateTimeParseException e) {
                            // ★ 捕获异常，提示错误，让用户重新输入 ★
                            System.out.print("❌ 日期格式错误（正确格式：yyyy-MM-dd），请重新输入：");
                            deadlineInput = scanner.nextLine();
                            // 注意：这里没有 break，循环会继续直到解析成功
                        }
                    }

                    String id = String.format("TSK%03d", idCounter++);
                    String createdAt = LocalDateTime.now().format(DATE_FORMATTER);
                    Task t = new Task(id, title, description, priority, status, deadline.format(DATE), createdAt);
                    tasks.add(t);
                    FileUtil.saveToFile(tasks);
                    System.out.println("添加成功！ID = " + id);
                    break;

                case 2:
                    System.out.print("请输入要删除的任务的ID：");
                    String ID = scanner.nextLine();
                    for (int i = 0; i < tasks.size(); i++) {
                        if (tasks.get(i).getId().equals(ID)) {
                            tasks.remove(i);
                            FileUtil.saveToFile(tasks);
                            System.out.println("已删除任务" + ID);
                            break;
                        }
                        System.out.println("未找到相关任务：" + ID);
                    }
                    break;

                case 3:
                    System.out.print("请输入要修改的任务的ID：");
                    String iD = scanner.nextLine();
                    for (int i = 0; i < tasks.size(); i++) {
                        if (tasks.get(i).getId().equals(iD)) {
                            System.out.print("请输入要修改的任务状态：");
                            String status1 = scanner.nextLine();
                            tasks.get(i).setStatus(status1);
                            System.out.println("已成功修改任务状态：" + iD);
                            FileUtil.saveToFile(tasks);
                            break;
                        }
                        System.out.println("未找到相关任务：" + iD);
                    }
                    break;

                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println("暂无任务。");
                        break;
                    }
                    System.out.println("\n--- 所有任务共（" + tasks.size() + "）个 ---");
                    for (Task t1 : tasks) {
                        System.out.println(t1);
                    }
                    break;

                case 5:
                    ArrayList<Task> sorted = new ArrayList<>(tasks);
                    Collections.sort(sorted, new Comparator<Task>() {
                        @Override
                        public int compare(Task t1, Task t2) {
                            return t1.getDeadline().compareTo(t2.getDeadline());
                        }
                    });
                    for (Task tb : sorted) {
                        System.out.println(tb);
                    }
                    break;

                case 6:
                    System.out.print("请输入要筛选的优先级（高/中/低）：");
                    String targetPriority = scanner.nextLine();

                    // ★ 1. 校验输入是否合法 ★
                    if (!targetPriority.equals("高") && !targetPriority.equals("中") && !targetPriority.equals("低")) {
                        System.out.println("❌ 优先级只能为：高、中、低，请重新操作！");
                        break;
                    }

                    // ★ 2. 遍历任务列表，筛选匹配的任务 ★
                    System.out.println("\n--- 筛选结果（优先级：" + targetPriority + "） ---");
                    boolean found = false; // 标记是否找到匹配的任务
                    for (Task task : tasks) {
                        if (task.getPriority().equals(targetPriority)) {
                            System.out.println(task);
                            found = true;
                        }
                    }

                    // ★ 3. 如果没找到任何匹配任务，提示用户 ★
                    if (!found) {
                        System.out.println("📭 当前没有 " + targetPriority + " 优先级的任务。");
                    }
                    break;

                case 0:
                    System.out.println("已安全退出系统。");
                    scanner.close();
                    FileUtil.saveToFile(tasks);
                    return;

                default:
                    System.out.println("无效输入，请输入0-5的数字。");


            }
        }
    }
}