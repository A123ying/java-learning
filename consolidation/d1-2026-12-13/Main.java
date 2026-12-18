package com.study.part1;

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setAge(166);
        System.out.println(s.getAge());
        System.out.println();
        s.setAge(100);
        System.out.println(s.getAge());
        s.setAge(-1);
        System.out.println(s.getAge());

        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle(2);
        shapes[1] = new Square(3);
        for (int i = 0; i < shapes.length; i++) {
            shapes[i].area();
        }
    }
}
