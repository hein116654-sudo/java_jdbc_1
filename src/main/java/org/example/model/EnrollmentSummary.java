package org.example.model;



public class EnrollmentSummary {
    private int courseId;
    private String courseName;
    private double totalFee;
    private int totalStudent;

    public EnrollmentSummary(int courseId, String courseName,
                             double totalFee, int totalStudent) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.totalFee = totalFee;
        this.totalStudent = totalStudent;
    }

    @Override
    public String toString() {
        return courseId + " | " + courseName +
                " | Total Fee = " + totalFee +
                " | Total Students = " + totalStudent;
    }
}
