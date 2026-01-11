package org.example.dao;


import org.example.model.Course;

import java.util.List;

public interface CourseDAO {
    void addCourse(Course course);
    List<Course> getAllCourses();
}
