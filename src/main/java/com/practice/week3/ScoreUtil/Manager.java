package com.practice.week3.ScoreUtil;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Manager {
    public static void main(String[] args) {
        Map<String, List<Integer>> classScores = new HashMap<>();  // 核心容器，这个Map用来存储每个班级的课程成绩

        try (BufferedReader br = new BufferedReader(new FileReader("scores.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");  // 按逗号切分
                // 格式校验，必须有3个部分
                if (parts.length != 3) {
                    System.out.println("数据格式错误" + line);
                    continue;
                }
                String className = parts[1].trim();  // 班级名 trim()是去除首尾两端空白的

                int score;
                try {
                    score = Integer.parseInt(parts[2].trim());  // 确保提取的分数为整数
                } catch (NumberFormatException e) {
                    System.out.println("跳过分数格式错误行" + line);
                    continue;
                }

                // 把成绩加入班级，避免了一个一个建List加进Map里面
                List<Integer> scores = classScores.get(className);
                if (scores == null) { // 如果没有这个班级，则创建一个空的列表
                    scores = new ArrayList<>();
                    classScores.put(className, scores);  // 建了班级和空列表
                }
                scores.add(score); // 往这个班级的列表中加入分数
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件不见了，请检查路径");
            return;
        } catch (IOException e) {
            System.out.println("文件加载失败");
            return;
        }

        // 如果没有任何数据，提前结束
        if (classScores.isEmpty()) {
            System.out.println("没有读取到任何有效成绩数据。");
            return;
        }


        // 计算每个班级的平均分
        Map<String, Double> AvgScores = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : classScores.entrySet()) { // entrySet() 可以把键值对拿出来放到一个集合里
            List<Integer> scores = entry.getValue(); // 这样班级和分数就有对应了
            double sum = 0;
            for (int s : scores) {
                sum += s;
            }
            AvgScores.put(entry.getKey(), sum / scores.size());

            List<Map.Entry<String, Double>> sortedList = new ArrayList<>(AvgScores.entrySet());
            Collections.sort(sortedList, new Comparator<Map.Entry<String, Double>>(){
                @Override
                public int compare(Map.Entry<String, Double> o1, Map.Entry<String, Double> o2) {
                    return o2.getValue().compareTo(o1.getValue());
                }
            });

            System.out.println("=== 班级成绩排名排名 ===");
            int num = 0;
            for (Map.Entry<String, Double> entry1 : sortedList) {
                if (num >= 3) {
                    break;
                }
                String className = entry1.getKey();
                double avgScore = entry1.getValue();
                int count = classScores.get(className).size();
                System.out.printf(" %s：平均分 %.2f 分（%d人）\n", className, avgScore, count);
                count ++;
            }
        }


    }


}


/**
这周我继续做了 Java 综合练习题，覆盖了集合、IO 流、异常处理、泛型、排序和日期处理。
 比如“班级成绩统计器”，从文件读取数据，用 HashMap 按班级分组计算平均分并排序；
 还有“文件去重合并器”，把两个文件的名字合并去重后按字母顺序输出到新文件。
 这些练习把之前学的零散知识点串起来了。

 学习了基本的 DDL 语句：CREATE TABLE（建表）、DROP TABLE（删表）；
 以及 DML 语句：INSERT INTO（插入数据）、SELECT（查询数据）、UPDATE（修改数据）、DELETE（删除数据）。

 建立了一个 Spring Boot 项目。
 了解了Spring Boot的Controller、Service、Mapper 三层结构。
 熟悉了@RestController、@Service、@Mapper、@Autowired等注解。
 创建了数据库表，连接了数据库，并使用 MyBatis 操作数据库。
 跑通了从 Postman 发送 JSON 请求 → 后端 Controller 接收 → Service 处理业务 → Mapper 操作数据库 → 返回统一响应 的完整链路。


统一响应格式和参数校验 === 统一响应让所有接口返回的结构保持一致，前端处理起来更方便；
 参数校验则是在请求刚进来的时候就拦截了非法数据，比如年龄不能为负数、邮箱格式要正确这些，避免了脏数据进入数据库。

以上就是本周的主要内容。整体感觉是从零散的知识点过渡到了能搭出一个完整的后端项目。

下周的目标是把本周练的基础能力和 Spring Boot 进一步打通，做更多完整的功能接口。
具体来说，首先会把之前练的“班级成绩统计器”一些小项目改造成 Web 版本
 完成增删改查、分页筛选、多表关联查询、事务和日志，周五打包部署，把整个开发流程从头到尾跑一遍。
 */