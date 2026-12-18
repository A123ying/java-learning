package com.study.part1;

public class Square extends Shape {
    private int l;

    public Square() {
    }

    public Square(int l) {
        this.l = l;
    }

    @Override
    public void area() {
        System.out.println(l * l);
    }
}
