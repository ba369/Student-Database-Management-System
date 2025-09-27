package com.student;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class studentDAO {
    private Connection conn;

    public studentDAO() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/orcl", 
                "username",
                "password"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Student
    public void addStudent(Student s) {
        try {
            String sql = "INSERT INTO STUDENTS (ROLL_NO, NAME, CLASS, AGE, MARKS) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getStudentClass());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getMarks());
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // View All Students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM STUDENTS");
            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("ROLL_NO"),
                    rs.getString("NAME"),
                    rs.getString("CLASS"),
                    rs.getInt("AGE"),
                    rs.getInt("MARKS")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching students: " + e.getMessage());
        }
        return students;
    }

    // Search Student by Roll No
    public Student getStudent(int rollNo) {
        try {
            String sql = "SELECT * FROM STUDENTS WHERE ROLL_NO=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt("ROLL_NO"),
                    rs.getString("NAME"),
                    rs.getString("CLASS"),
                    rs.getInt("AGE"),
                    rs.getInt("MARKS")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error searching student: " + e.getMessage());
        }
        return null;
    }

    // Update Student
    public void updateStudent(Student s) {
        try {
            String sql = "UPDATE STUDENTS SET NAME=?, CLASS=?, AGE=?, MARKS=? WHERE ROLL_NO=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getStudentClass());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getMarks());
            ps.setInt(5, s.getRollNo());
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Student updated successfully!");
            else System.out.println("Student not found!");
        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    // Delete Student
    public void deleteStudent(int rollNo) {
        try {
            String sql = "DELETE FROM STUDENTS WHERE ROLL_NO=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, rollNo);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Student deleted successfully!");
            else System.out.println("Student not found!");
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}

