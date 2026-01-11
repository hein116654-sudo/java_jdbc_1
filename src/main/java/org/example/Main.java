package org.example;

import org.example.dao.*;
import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.model.Student;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAOImpl();
        CourseDAO courseDAO = new CourseDAOImpl();
        EnrollmentDAO enrollmentDAO = new EnrollmentDAOImpl();

        while (true) {
            System.out.println("""
            ===== MENU =====
            1. Add Student
            2. Update Student
            3. Add Course
            4. Enroll Student
            5. Student-Course List
            6. Course Summary
            0. Exit
            """);

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    sc.nextLine();
                    System.out.print("Name: ");
                    String n = sc.nextLine();
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Age: ");
                    int a = sc.nextInt();
                    studentDAO.addStudent(new Student(n,e,a));
                }

                case 2 -> {
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();
                    Student s = studentDAO.getStudentById(id);
                    if (s == null) break;

                    sc.nextLine();
                    System.out.print("New Name: ");
                    s.setName(sc.nextLine());
                    System.out.print("New Email: ");
                    s.setEmail(sc.nextLine());
                    System.out.print("New Age: ");
                    s.setAge(sc.nextInt());
                    studentDAO.updateStudent(s);
                }

                case 3 -> {
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String cn = sc.nextLine();
                    System.out.print("Fee: ");
                    double f = sc.nextDouble();
                    courseDAO.addCourse(new Course(cn,f));
                }

                case 4 -> {
                    courseDAO.getAllCourses()
                            .forEach(c ->
                                    System.out.println(c.getId()+" "+c.getName()+" "+c.getFee()));

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();

                    enrollmentDAO.enrollStudent(
                            new Enrollment(sid,cid, LocalDate.now()));
                }

                case 5 ->
                        enrollmentDAO.getStudentCourseDetails()
                                .forEach(d ->
                                        System.out.println(
                                                d.getStudentName()+" -> "+
                                                        d.getCourseName()+" ("+d.getCourseFee()+")"));

                case 6 ->
                        enrollmentDAO.getEnrollmentSummary()
                                .forEach(System.out::println);

                case 0 -> System.exit(0);
            }
        }
    }
}
