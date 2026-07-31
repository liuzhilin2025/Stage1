package com.practice.review.basic.p8;

/**
 * 泛型键值对类
 * @param <K> 键的类型
 * @param <V> 值的类型
 */
public class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    /**
     * 返回一个新的 Pair，键和值互换
     * @return Pair<V, K> 键值交换的新对象
     */
    public Pair<V, K> reverse() {
        return new Pair<>(this.value, this.key);
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}