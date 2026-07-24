package com.practice.project.ledger;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {
    private static final String FILE_PATH = "ledger.txt";

    public static ArrayList<Transaction> loadFromFile() {
        ArrayList<Transaction> ledgers = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println("首次启动，未发现历史数据文件，已创建空记账本");
            return ledgers;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String id = parts[0];
                    String type = parts[1];
                    String category = parts[2];
                    double amount = Double.parseDouble(parts[3]);
                    String note = parts[4];
                    String date = parts[5];
                    Transaction t = new Transaction(id, type, category, amount, note, date);
                    ledgers.add(t);
                }
                System.out.println("已成功加载" + ledgers.size() + "条数据。");
            }
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
        return ledgers;
    }

    public static void saveToFile(ArrayList<Transaction> ledgers) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Transaction t : ledgers) {
                String line = t.getId() + "," + t.getType() + "," + t.getCategory() + "," + t.getAmount() + "," + t.getNote() + "," + t.getDate();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("数据已保存。");
        } catch (IOException e) {
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }
}






// 第一，系统复习了Java的核心语法。我完成了12道综合练习题，覆盖了集合、IO流、异常处理、递归和接口这些重点。
// 特别是HashSet的去重机制，我亲手重写了equals和hashCode，彻底搞懂了对象比较的底层逻辑。
// 文件读写这块，也规范成了try-with-resources的写法，避免资源泄漏。
//  第二，试着做了一个可以记账的小项目，支持收支记录、增删改查、金额排序和统计，数据存在文件里，重启不丢失。
//  第三，开始往工程化方向走。我把之前的Stage1项目用Maven重新整理，引入了Logback日志框架，取代了System.out.println。
//  还用Git把代码推送到了GitHub，建立了版本管理的习惯 Stage1
// 下周的计划是进入Spring Boot实战周，把控制台项目迁移到Web端。
// 具体来说，周一到周二搭建框架，周三写RESTful接口，周四做统一异常处理，周五练事务，周六把员工管理系统做成Web版，周日打包部署。
// 目标就是让代码能通过浏览器访问，数据存进数据库里。

