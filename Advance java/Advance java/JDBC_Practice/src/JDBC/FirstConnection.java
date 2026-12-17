
package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class FirstConnection {

    public static void main(String[] args) {

        try {

            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Driver Loaded Successfully!");

            // Step 2: Database Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_demo",
                "root",
                "root"
            );

            System.out.println("Database Connected Successfully!");

            // Step 3: Student Marks
            int java = 85;
            int cpp = 90;
            int sql = 80;

            // Step 4: Calculation in Java
            int total = java + cpp + sql;

            double percentage = (total / 300.0) * 100;

            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage);

            // Step 5: Insert Data
            String query = "INSERT INTO student_result VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);
            ps.setString(2, "Rahul");
            ps.setInt(3, java);
            ps.setInt(4, cpp);
            ps.setInt(5, sql);
            ps.setInt(6, total);
            ps.setDouble(7, percentage);

            int result = ps.executeUpdate();

            System.out.println(result + " Record Inserted Successfully!");

            // Step 6: Close Connection
            ps.close();
            con.close();

            System.out.println("Connection Closed!");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
