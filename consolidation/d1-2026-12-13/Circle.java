package com.study.part1;

public class Circle extends Shape {
    private int r;

    public Circle() {
    }

    public Circle(int r) {
        this.r = r;
    }

    @Override
    public void area() {
        System.out.println(Math.PI * r * r);
    }
}
