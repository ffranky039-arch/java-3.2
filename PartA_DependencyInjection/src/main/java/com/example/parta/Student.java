package com.example.parta;
public class Student {
    private String name;
    private Course course;
    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }
    public void info() {
        System.out.println("Student: " + name + ", Course: " + course.getTitle());
    }
}
