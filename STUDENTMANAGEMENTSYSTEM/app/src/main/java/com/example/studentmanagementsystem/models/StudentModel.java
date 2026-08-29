package com.example.studentmanagementsystem.models;

public class StudentModel {

    String name, rollNo, year;
    double cgpa;
    int attendance;

    public StudentModel() {}

    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public String getYear() { return year; }
    public double getCgpa() { return cgpa; }
    public int getAttendance() { return attendance; }
}