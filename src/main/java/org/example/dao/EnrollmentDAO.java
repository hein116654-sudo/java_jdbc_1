package org.example.dao;


import org.example.model.Enrollment;
import org.example.model.EnrollmentSummary;
import org.example.model.StudentCourseDTO;

import java.util.List;

public interface EnrollmentDAO {
    void enrollStudent(Enrollment enrollment);
    List<StudentCourseDTO> getStudentCourseDetails();
    List<EnrollmentSummary> getEnrollmentSummary();
}
