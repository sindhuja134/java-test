package com.test;
import java.util.ArrayList;

class Student {
    int studentId;
    String name;
    int marks;

    Student(int studentId, String name, int marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(studentId + " " + name + " " + marks);
    }
}
	

