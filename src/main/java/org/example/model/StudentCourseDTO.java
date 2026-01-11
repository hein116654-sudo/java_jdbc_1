package org.example.model;


public class StudentCourseDTO {
    private String studentName;
    private String courseName;
    private double courseFee;

    public StudentCourseDTO(String studentName, String courseName, double courseFee) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    public String getStudentName() { return studentName; }
    public String getCourseName() { return courseName; }
    public double getCourseFee() { return courseFee; }
}
