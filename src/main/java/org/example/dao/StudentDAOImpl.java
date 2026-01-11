package org.example.dao;


import org.example.model.Student;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.*;

public class StudentDAOImpl implements StudentDAO {

    public void addStudent(Student s) {
        String sql = "INSERT INTO student(name,email,age) VALUES(?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.executeUpdate();
            System.out.println("Student added ✔");

        } catch (Exception e) { e.printStackTrace(); }
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM student WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new Student(id,
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"));

        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM student")) {

            while (rs.next())
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age")));

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void updateStudent(Student s) {
        String sql = "UPDATE student SET name=?,email=?,age=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
            System.out.println("Student updated ✔");

        } catch (Exception e) { e.printStackTrace(); }
    }
}
