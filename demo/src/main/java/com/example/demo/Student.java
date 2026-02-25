package com.example.demo;

public class Student {
    private int id;
    private String name;
    private double marks;

    // Getters and Setters are REQUIRED so Spring Boot can automatically
    // translate the incoming JSON into this Java object.

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }
}
