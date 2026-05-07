package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Test {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sys?useSSL=false";
        String user = "root";
        String password = "1234";

        // Employee details to add
        String name = "Michael Brown";
        String position = "Consultant";
        double salary = 85000.00;
        String hireDate = "2025-06-01";

        // Insert employee query
        String insertQuery = "INSERT INTO employees (name, position, salary, hire_date) VALUES (?, ?, ?, ?)";
        // Select all employees query
        String selectQuery = "SELECT * FROM employees";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // Insert employee
            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, name);
                pstmt.setString(2, position);
                pstmt.setDouble(3, salary);
                pstmt.setString(4, hireDate);

                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Employee added successfully.");
                } else {
                    System.out.println("Failed to add employee.");
                }
            }

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectQuery)) {

                System.out.println("ID | Name         | Position    | Salary   | Hire Date");
                System.out.println("-----------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String empName = rs.getString("name");
                    String empPosition = rs.getString("position");
                    double empSalary = rs.getDouble("salary");
                    String empHireDate = rs.getString("hire_date");

                    System.out.printf("%-3d| %-12s| %-11s| %-9.2f| %s%n",
                            id, empName, empPosition, empSalary, empHireDate);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
