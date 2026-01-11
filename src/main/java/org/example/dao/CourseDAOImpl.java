package org.example.dao;


import org.example.model.Course;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.*;

public class CourseDAOImpl implements CourseDAO {

    public void addCourse(Course c) {
        String sql = "INSERT INTO course(name,fee) VALUES(?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setDouble(2, c.getFee());
            ps.executeUpdate();
            System.out.println("Course added ✔");

        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM course")) {

            while (rs.next())
                list.add(new Course(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("fee")));

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
