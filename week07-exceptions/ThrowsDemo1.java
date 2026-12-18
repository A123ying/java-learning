package com.study.part2.yichang;

public class ThrowsDemo1 {
    public static void main(String[] args) {
        try {
            check(-1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            check(18);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void check(int age) throws Exception {
        if (age < 0) {
            throw new Exception("年龄不对");
        }
        System.out.println("年龄：" + age);
    }
}
