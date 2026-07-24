package com.practice.week2;

import java.io.*;
import java.util.*;

// 智能家居设备管理系统
public class DeviceManager {
    private static int idCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Device> devices = loadDevices();
        // 启动时自动加载文件
        // Key(键)是String类型的设备ID，Value(值)是Device类型的对象（灯泡、空调等）
        idCounter = devices.size() + 1;

        while (true) {
            System.out.println("\n========= 智能家居管理系统 =========");
            System.out.println("  1. 添加设备");
            System.out.println("  2. 删除设备（按ID）");
            System.out.println("  3. 修改设备功率（按ID）");
            System.out.println("  4. 查看所有设备");
            System.out.println("  5. 按功率排序（升序）");
            System.out.println("  6. 按名称长度排序（降序）");
            System.out.println("  0. 退出系统");
            System.out.println("====================================");
            System.out.println("请选择操作：");

            int choice = 0;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("请输入0-6的数字。");
                scanner.nextLine();
                continue;
            }

            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("\n请选择设备类型（1.灯泡，2.空调，3.电视）：");
                    int type = scanner.nextInt();
                    scanner.nextLine();

                    if (type < 1 || type > 3) {
                        System.out.println("无效类型，请重新选择！");
                        break;
                    }

                    System.out.print("请输入设备名称：");
                    String name = scanner.nextLine();

                    double power = 0;
                    while (true) {
                        System.out.print("请输入功率（瓦特，必须为正数）：");
                        try {
                            power = scanner.nextDouble();
                            if (power <= 0) {
                                System.out.println("功率必须大于0，请重新输入！");
                                continue;
                            }
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("输入格式错误，请输入数字！");
                            scanner.nextLine();
                        }

                    }
                    scanner.nextLine();

                    Device device = null; // 先声明一个父类引用里面是空的

                    if (type == 1) {
                        // 多态：new的是子类，但赋值给父类引用
                        System.out.print("请输入亮度（1-100）：");
                        int brightness = scanner.nextInt();
                        scanner.nextLine();
                        device = new Light(name, power, brightness);
                    } else if (type == 2) {
                        System.out.print("请输入当前温度（℃）：");
                        double temp = scanner.nextDouble();
                        scanner.nextLine();
                        device = new AirConditioner(name, power, temp);
                    } else if (type == 3) {
                        System.out.print("请输入屏幕尺寸（英寸）：");
                        int size = scanner.nextInt();
                        scanner.nextLine();
                        device = new TV(name, power, size);
                    }

                    String id = String.format("D%03d", idCounter++);
                    devices.put(id, device);
                    System.out.println("设备添加成功！ID = " + id);
                    break;

                case 2:
                    System.out.print("请输入要删除的设备ID：");
                    String delID = scanner.nextLine();
                    Device removed = devices.remove(delID);

                    if (removed != null) {
                        System.out.println("已删除" + delID + "(设备名称：" + removed + ")");
                    } else {
                        System.out.println("查无此设备ID：" + delID);
                    }
                    break;

                case 3:
                    System.out.print("请输入要修改的设备ID：");
                    String searchID = scanner.nextLine();
                    if (devices.containsKey(searchID)) {
                        Device d = devices.get(searchID);
                        System.out.print("请输入新的功率（瓦特）：");
                        double newPower = scanner.nextDouble();
                        scanner.nextLine();
                        if (newPower <= 0) {
                            System.out.println("功率必须大于0！");
                        } else {
                            d.setPower(newPower);
                            System.out.println("功率修改成功！");
                        }
                    } else {
                        System.out.println("查无此设备ID：" + searchID);
                    }
                    break;

                case 4:
                    if (devices.isEmpty()) {
                        System.out.println("设备列表是空的");
                    } else {
                        System.out.println("\n--- 设备列表（共" + devices.size() + "台） ---");
                        for (String key : devices.keySet()) {
                            Device value = devices.get(key);
                            System.out.println(key + "————" + value);
                        }
                    }
                    break;

                case 5:
                    if (devices.isEmpty()) {
                        System.out.println("设备列表为空，无法排序。");
                        break;
                    }
                    // 1. 将HashMap的值转为ArrayList
                    ArrayList<Device> sortedByPower = new ArrayList<>(devices.values());
                    // 2. 使用Collections.sort(),因为Device实现了Comparable
                    Collections.sort(sortedByPower);
                    // 3. 打印排序后的列表
                    System.out.println("\n--- 按功率升序排序 ---");
                    for (Device d : sortedByPower) {
                        System.out.println(d);  //这里会调用Device的toString()
                    }
                    break;

                case 6:
                    if (devices.isEmpty()) {
                        System.out.println("设备列表为空，无法排序。");
                        break;
                    }
                    ArrayList<Device> sortedByNamelen = new ArrayList<>(devices.values());
                    // 使用匿名内部类Comparator，按名称长度降序
                    Collections.sort(sortedByNamelen, new Comparator<Device>() {
                        @Override
                        public int compare(Device d1, Device d2) {
                            return d2.getName().length() - d1.getName().length();
                        }
                    });
                    System.out.println("\n--- 按名称长度降序排列 ---");
                    for (Device d : sortedByNamelen) {
                        System.out.println(d);
                    }
                    break;

                case 0:
                    saveDevices(devices);
                    System.out.println("系统已退出。");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效输入，请输入0-6。");
            }
        }
    }

    public static void saveDevices(HashMap<String, Device> devices) {
        // 文件格式：设备类型，ID，名称，功率，特有属性
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("devices.txt"))) {
            for (String id : devices.keySet()) {
                Device d = devices.get(id);
                String line = "";

                // 判断设备类型，并拼接待有属性
                if (d instanceof Light) {
                    Light l = (Light) d; // 向下转型，才能拿到亮度
                    line = "Light," + id + "," + d.getName() + "," + d.getPower() + "," + l.getBrightness();
                } else if (d instanceof AirConditioner) {
                    AirConditioner ac = (AirConditioner) d;
                    line = "AC," + id + "," + d.getName() + "," + d.getPower() + "," + ac.getTemp();
                } else if (d instanceof TV) {
                    TV tv = (TV) d;
                    line = "TV," + id + "," + d.getName() + "," + d.getPower() + "," + tv.getSize();
                }

                writer.write(line);
                writer.newLine(); // 换行
            }
            System.out.println("数据已备份至devices.txt");
        } catch (IOException e) {
            System.out.println("保存失败：" + e.getMessage());
        }
    }

    /**
     * 从 devices.txt 加载设备数据
     * 返回一个 HashMap，如果文件不存在则返回空的 HashMap
     */
    public static HashMap<String, Device> loadDevices() {
        HashMap<String, Device> devices = new HashMap<>();
        File file = new File("devices.txt");

        if (!file.exists()) {
            System.out.println("首次启动，未发现历史数据文件");
            return devices;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 5) continue;

                String type = parts[0];
                String id = parts[1];
                String name = parts[2];
                double power = Double.parseDouble(parts[3]);

                Device d = null;
                // 根据类型还原对象
                switch (type) {
                    case "Light":
                        int brightness = Integer.parseInt(parts[4]);
                        d = new Light(name, power, brightness);
                        break;

                    case "AC":
                        double temp = Double.parseDouble(parts[4]);
                        d = new AirConditioner(name, power, temp);
                        break;

                    case "TV":
                        int size = Integer.parseInt(parts[4]);
                        d = new TV(name, power, size);
                        break;
                }
                if (d != null) {
                    devices.put(id, d);
                }
            }
            System.out.println("成功加载" + devices.size() +"台设备数据。");
        } catch (IOException e) {
            System.out.println("读取文件失败：" + e.getMessage());
        }
        return devices;
    }
}
