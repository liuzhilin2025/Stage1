package com.practice.day13;

/**
 * 自定义异常：燃油不足异常
 * 继承 Exception 表示它是“受检异常”（编译器会逼你处理它）
 */
public class FuelLowException extends Exception{

    public FuelLowException(String message) {
        super(message);
    }
}
