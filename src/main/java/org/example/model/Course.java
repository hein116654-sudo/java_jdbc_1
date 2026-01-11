package org.example.model;



public class Course {
    private int id;
    private String name;
    private double fee;

    public Course() {}

    public Course(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    public Course(int id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getFee() { return fee; }
}
