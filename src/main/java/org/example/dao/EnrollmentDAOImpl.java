package org.example.dao;


import org.example.model.Enrollment;
import org.example.model.EnrollmentSummary;
import org.example.model.StudentCourseDTO;
import org.example.util.DBConnection;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class EnrollmentDAOImpl implements EnrollmentDAO {

    public void enrollStudent(Enrollment e) {
        String sql =
                "INSERT INTO enrollment(student_id,course_id,enroll_date) VALUES(?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setDate(3, Date.valueOf(e.getEnrollDate()));
            ps.executeUpdate();
            System.out.println("Enrollment success ✔");

        } catch (Exception ex) { ex.printStackTrace(); }
    }

    public List<StudentCourseDTO> getStudentCourseDetails() {
        List<StudentCourseDTO> list = new ArrayList<>();

        String sql = """
        SELECT s.name student_name,c.name course_name,c.fee
        FROM enrollment e
        JOIN student s ON e.student_id=s.id
        JOIN course c ON e.course_id=c.id
        """;

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next())
                list.add(new StudentCourseDTO(
                        rs.getString("student_name"),
                        rs.getString("course_name"),
                        rs.getDouble("fee")));

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public List<EnrollmentSummary> getEnrollmentSummary() {
        List<EnrollmentSummary> list = new ArrayList<>();

        String sql = """
        SELECT e.course_id,c.name,
               SUM(c.fee) total_fee,
               COUNT(e.student_id) total_student
        FROM enrollment e
        JOIN course c ON e.course_id=c.id
        GROUP BY e.course_id
        """;

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next())
                list.add(new EnrollmentSummary(
                        rs.getInt("course_id"),
                        rs.getString("name"),
                        rs.getDouble("total_fee"),
                        rs.getInt("total_student")));

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
