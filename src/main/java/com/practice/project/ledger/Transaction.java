package com.practice.project.ledger;

public class Transaction {

    protected String id;
    protected String type;
    protected String category;
    protected double amount;
    protected String note;
    protected String date;

    public Transaction(String id, String type, String category, double amount, String note, String date) {
        this.id = id;
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.note = note;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", category='" + category + '\'' +
                ", amount=" + amount +
                ", note='" + note + '\'' +
                ", date='" + date + '\'' +
                '}';
    }

}


// 你需要实现一个命令行交互程序，帮助用户记录和管理收支流水。
//1. 核心实体类 Transaction
//• 属性：String id（自动生成，格式 TXN001）、String type（收入/支出）、String category（分类，如餐饮/购物/工资）、
// double amount、String note（备注）、String date（格式 yyyy-MM-dd HH:mm）。
//• 提供全参构造方法、Getter/Setter、toString 方法。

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