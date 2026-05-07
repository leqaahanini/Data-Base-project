package application;

import java.sql.*;



public class Main {
	
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/lab?useSSL=false";
        String user = "root";
        String password = "1234";
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL");
            System.out.println("the conn is"+conn.toString());
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
