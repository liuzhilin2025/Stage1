package com.practice.project.ledger;

import com.practice.project.ledger.FileUtil;

import java.awt.geom.Arc2D;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class TransactionManager {
    private static int idCounter = 1;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {

        ArrayList<Transaction> ledgers = FileUtil.loadFromFile();
        Scanner scanner = new Scanner(System.in);
        idCounter = ledgers.size() + 1;

        // ★ 从已有记录中计算最大 ID，保证新 ID 不重复 ★
        for (Transaction t : ledgers) {
            String idStr = t.getId().replace("TXN", "");
            int num = Integer.parseInt(idStr);
            if (num >= idCounter) {
                idCounter = num + 1;
            }
        }

        while (true) {
            System.out.println("\n ========= 个人记账本 =========");
            System.out.println("    1. 添加一笔记录");
            System.out.println("    2. 删除记录（按ID）");
            System.out.println("    3. 查看所有记录");
            System.out.println("    4. 按金额降序排序并打印");
            System.out.println("    5. 统计总收入/总支出/结余");
            System.out.println("    0. 退出系统");
            System.out.println("================================");
            System.out.print("请选择操作：");

            int choice = 0;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("请输入数字。");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("请输入记录类型（收入/支出）：");
                    String type = scanner.nextLine();
                    System.out.print("请输入分类（餐饮/购物/工资/其他）：");
                    String category = scanner.nextLine();
                    System.out.print("请输入金额：");
                    double amount = 0;

                    try {
                        amount = scanner.nextDouble();
                        scanner.nextLine();
                    } catch (Exception e) {
                        System.out.println("金额格式错误！");
                        scanner.nextLine();
                        continue;
                    }
                    if (amount <= 0) {
                        System.out.println("金额必须大于0。");
                        return;
                    }
                    if (type.equals("支出") && amount > 0) {
                        amount = -amount;
                    }
                    System.out.print("备注：");
                    String note = scanner.nextLine();
                    String date = LocalDateTime.now().format(DATE_FORMATTER);
                    String id = String.format("TXN%03d", idCounter++);
                    Transaction t = new Transaction(id, type, category, amount, note, date);
                    ledgers.add(t);
                    FileUtil.saveToFile(ledgers);
                    System.out.println("添加成功！ID =" + id);
                    break;

                case 2:
                    System.out.print("请输入要删除记录的ID：");
                    String ID = scanner.nextLine();
                    for (int i = 0; i < ledgers.size(); i++) {
                        if (ledgers.get(i).getId().equals(ID)) {
                            ledgers.remove(i);
                            FileUtil.saveToFile(ledgers);
                            System.out.println("已删除记录" + ID);
                            break;
                        }
                        System.out.println("未找到相应记录：" + ID);
                    }
                    break;

                case 3:
                    if (ledgers.isEmpty()) {
                        System.out.println("暂无记录。");
                        return;
                    }
                    System.out.println("\n--- 所有记录共（" + ledgers.size() + "）条 ---");
                    for (Transaction tb : ledgers){
                        System.out.println(tb);
                    }
                    break;

                case 4:
                    if (ledgers.isEmpty()) {
                        System.out.println("暂无记录。");
                        return;
                    }
                    ArrayList<Transaction> sorted = new ArrayList<>(ledgers);
                    Collections.sort(sorted, new Comparator<Transaction>() {
                        @Override
                        public int compare(Transaction t1, Transaction t2) {
                            return Double.compare(t2.getAmount(), t1.getAmount());
                        }
                    });
                    for (Transaction ta : sorted) {
                        System.out.println(ta);
                    }
                    break;

                case 5:
                    double income = 0;
                    double expense = 0;
                    for (Transaction tc : ledgers) {
                        if (tc.getAmount() > 0) {
                            income += tc.getAmount();
                        } else {
                            expense += -tc.getAmount();
                        }
                    }
                    double balance = income - expense;
                    System.out.println("\n--- 统计信息 ---");
                    System.out.println("💰 总收入：" + income + " 元");
                    System.out.println("💰 总支出：" + expense + " 元");
                    System.out.println("💰 结余：" + balance + " 元");

                    break;

                case 0:
                    System.out.println("以安全退出系统。");
                    scanner.close();
                    FileUtil.saveToFile(ledgers);
                    return;

                default:
                    System.out.println("无效输入，请输入0-5的数字。");

            }
        }
    }

}


// ========= 个人记账本 =========
//  1. 添加一笔记录
//  2. 删除记录（按ID）
//  3. 查看所有记录
//  4. 按金额降序排序并打印
//  5. 统计总收入/总支出/结余
//  0. 退出系统
//================================
//请选择操作：

//3. 数据存储（核心要求）
//• 程序启动时，自动从项目根目录的 ledger.txt 文件加载数据。
//• 每次添加或删除后，自动保存到文件。
//• 文件格式自定（建议 CSV 或 JSON 风格，只要能读写就行）。
//• 如果文件不存在，首次启动自动创建空文件，不报错。
//4. 异常处理
//• 添加金额时，如果输入负数或非数字，捕获异常并提示“请输入合法金额”。
//• 删除时，如果输入的 ID 不存在，提示“查无此记录”。

// ✅ 验收清单（做完后自己检查）
//□ 首次运行，文件不存在时能正常启动，不崩溃。
//□ 添加一笔记录后，退出程序，再重启，数据还在。
//□ 删除记录后，文件同步更新。
//□ 按金额降序排序正常。
//□ 统计功能：总收入、总支出、结余计算正确。
//□ 输入字母时，程序提示“请输入数字”并重新等待输入，不崩溃。

// 💡 提示（如果你卡住了）
//1. ID 自动生成：维护一个 int counter，启动时从文件中读取最大 ID 作为初始值。
//2. 文件格式：可以用 id,type,category,amount,note,date 保存，每行一笔记录。
//3. 日期生成：用 LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))。
//4. 金额校验：在 addTransaction 方法里用 try-catch 捕获 NumberFormatException 或 IllegalArgumentException。