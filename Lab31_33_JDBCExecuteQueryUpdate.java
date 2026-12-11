package labs;

import java.sql.*;
import java.util.Scanner;

public class Lab31_33_JDBCExecuteQueryUpdate {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            DBUtil.initialize();
            try (Connection con = DBUtil.getConnection()) {
                System.out.print("Student id: "); int id = in.nextInt(); in.nextLine();
                System.out.print("Name: "); String name = in.nextLine();
                System.out.print("Course: "); String course = in.nextLine();
                System.out.print("Marks: "); double marks = in.nextDouble();

                try (Statement st = con.createStatement()) {
                    int changed = st.executeUpdate("INSERT OR REPLACE INTO Student "
                            + "(id,name,course,marks) VALUES (" + id + ",'"
                            + name.replace("'", "''") + "','" + course.replace("'", "''")
                            + "'," + marks + ")");
                    System.out.println("Rows inserted/updated: " + changed);
                }
                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                    while (rs.next()) System.out.printf("%d %s %s %.2f%n",
                            rs.getInt("id"), rs.getString("name"),
                            rs.getString("course"), rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
