package com.student;

public class Student {
    private int rollNo;
    private String name;
    private String studentClass;
    private int age;
    private int marks;

    public Student(int rollNo, String name, String studentClass, int age, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.studentClass = studentClass;
        this.age = age;
        this.marks = marks;
    }

    // Getters and Setters
    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getStudentClass() { return studentClass; }
    public int getAge() { return age; }
    public int getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }
    public void setAge(int age) { this.age = age; }
    public void setMarks(int marks) { this.marks = marks; }
}
