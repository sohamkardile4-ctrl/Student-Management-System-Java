package com.intern.sms.model;

public class Student {

    private final int id;
    private String name;
    private String email;
    private String course;
    private int year;
    private double cgpa;

    public Student(int id, String name, String email,
                   String course, int year, double cgpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.year = year;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Email: " + email
                + ", Course: " + course
                + ", Year: " + year
                + ", CGPA: " + cgpa;
    }
}
