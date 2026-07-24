package com.practice.review.p6;

import java.util.HashSet;
import java.util.Objects;

public class Student {
    protected int id;
    protected String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id && Objects.equals(name, student.name);

        // this 是当前正在比较的对象（比如 s1）。
        // o 是传入的另一个对象（比如 s2）。
        // == 比较的是内存地址。
        // o == null：如果传进来的对象是空的，那肯定不相等，直接返回 false。
        // 如果不加这一行，下一步强制类型转换 (Student) o 会直接抛出 NullPointerException（空指针异常），程序直接崩掉。
        // 2. getClass() != o.getClass()：   getClass() 返回对象的运行时类信息。
        // 比如 o 是一个 Teacher 对象，而当前类是 Student，那就直接返回 false。
        // 如果不加这一行，强行把 Teacher 转成 Student，会抛出 ClassCastException（类型转换异常）。
        // 注意：这里用了 getClass() 而不是 instanceof。
        // instanceof 在子类继承父类时可能允许子类通过检查，而 getClass() 要求必须是完全相同的类，这在 equals 规范中更严格（符合《Effective Java》推荐）。
        // 已经通过了第二关的检查（确定 o 是 Student 类型且不为空），这里就可以安全地把 o 强制转换成 Student 对象，以便提取里面的 id 和 name。
        // id == student.id：int 类型是基本数据类型，直接用 == 比较数值是否相等。

        // Objects.equals(name, student.name)：
        // 这是 java.util.Objects 工具类提供的一个空指针安全的比较方法。
        // 如果直接写 name.equals(student.name)，假如 name 是 null，会抛出 NullPointerException。
        // 但 Objects.equals(null, "张三") 会自动返回 false，不会报错。
        // 它等价于：(name == null ? student.name == null : name.equals(student.name))，但写法更优雅。
    }


    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();

        Student s1 = new Student(1, "张三");
        Student s2 = new Student(1, "张三");

        students.add(s1);
        students.add(s2);

        System.out.println("集合的大小为：" + students.size());

        // 遍历查看具体内容（验证是否去重成功）
        for (Student s : students) {
            System.out.println("学生 ID：" + s.getId() + "，姓名：" + s.getName());
        }
    }
}

// 如果不重写 equals 和 hashCode：HashSet 会使用 Object 类的默认实现——比较两个对象的内存地址。
// 虽然 s1 和 s2 的内容一模一样，但它们是 new 出来的两个不同对象，内存地址不同，HashSet会认为它们是不同的元素，所以集合里会有 2 个元素。

// 如果重写了 equals 和 hashCode：HashSet 会根据你定义的规则（这里是比较 id 和 name）来判断，内容一样就视为同一个对象，集合里就只有 1 个元素。




// 题目：创建一个 Student 类，包含 int id 和 String name。在 main 方法中，创建两个对象：
//• Student s1 = new Student(1, "张三");
//• Student s2 = new Student(1, "张三");
//把它们放入 HashSet<Student> 中。
//问题：如果不重写 equals 和 hashCode，此时 HashSet 中会有几个元素？
//要求：请在你的代码中显式地重写 equals 和 hashCode 方法，使得 HashSet 认为 s1 和 s2 是相同对象（即只能存一个进去），并打印出集合的大小。