package com.practice.review.basic.p10;

public enum OrderStatus {

    // 1. 枚举列表（带中文描述）
    PENDING("待支付"),
    PAID("已支付"),
    SHIPPED("已发货"),
    DELIVERED("已送达"),
    CANCELED("已取消");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    // 核心业务逻辑：流转到下一个状态
    public static OrderStatus nextStatus(OrderStatus current) {

        // 终态（已送达、已取消）不能继续流转
        if (current == DELIVERED || current == CANCELED) {
            throw new IllegalStateException("当前状态为【" + current.getDescription() + "】，无法继续流转！");
        }

        // 正常流转
        switch (current) {
            case PENDING:
                return PAID;

            case PAID:
                return SHIPPED;

            case SHIPPED:
                return DELIVERED;

            default:
                return current;
        }
    }

    public static void main(String[] args) {
        OrderStatus status = OrderStatus.PENDING;
        System.out.println("当前状态：" + status.getDescription());

        // 流转到已支付
        status = OrderStatus.nextStatus(status);
        System.out.println("流转后状态：" + status.getDescription());

        // 流转到已发货
        status = OrderStatus.nextStatus(status);
        System.out.println("流转后状态：" + status.getDescription());

        // 流转到已送达
        status = OrderStatus.nextStatus(status);
        System.out.println("流转后状态：" + status.getDescription());

        // ★ 故意试试从已送达继续流转（会报错拦截）
        try {
            status = OrderStatus.nextStatus(status);
        } catch (IllegalStateException e) {
            System.out.println("拦截成功：" + e.getMessage());
        }
    }
}
