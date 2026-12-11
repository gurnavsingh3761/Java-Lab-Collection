package labs;

import java.sql.*;
import java.util.Scanner;

public class Lab37_39_MenuDrivenJDBCCrud {
    public static void main(String[] args) throws SQLException {
        DBUtil.initialize();
        try (Connection con = DBUtil.getConnection(); Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\\n1-Add  2-Display All  3-Search by ID  4-Update  5-Delete  6-Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();
                if (choice == 6) break;
                switch (choice) {
                    case 1 -> {
                        System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Course: "); String course = sc.nextLine();
                        System.out.print("Marks: "); double marks = sc.nextDouble();
                        try (PreparedStatement p = con.prepareStatement(
                                "INSERT INTO Student VALUES(?,?,?,?)")) {
                            p.setInt(1,id); p.setString(2,name); p.setString(3,course);
                            p.setDouble(4,marks); p.executeUpdate(); System.out.println("Added.");
                        }
                    }
                    case 2 -> display(con, "SELECT * FROM Student", null);
                    case 3 -> {
                        System.out.print("ID: "); int id = sc.nextInt();
                        display(con, "SELECT * FROM Student WHERE id=?", id);
                    }
                    case 4 -> {
                        System.out.print("ID and new marks: "); int id = sc.nextInt();
                        double marks = sc.nextDouble();
                        try (PreparedStatement p = con.prepareStatement(
                                "UPDATE Student SET marks=? WHERE id=?")) {
                            p.setDouble(1,marks); p.setInt(2,id);
                            System.out.println("Updated rows: " + p.executeUpdate());
                        }
                    }
                    case 5 -> {
                        System.out.print("ID: "); int id = sc.nextInt();
                        try (PreparedStatement p = con.prepareStatement(
                                "DELETE FROM Student WHERE id=?")) {
                            p.setInt(1,id); System.out.println("Deleted rows: " + p.executeUpdate());
                        }
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
    private static void display(Connection c, String sql, Integer id) throws SQLException {
        try (PreparedStatement p = c.prepareStatement(sql)) {
            if (id != null) p.setInt(1,id);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) System.out.printf("%d | %s | %s | %.2f%n",
                        r.getInt("id"), r.getString("name"), r.getString("course"),
                        r.getDouble("marks"));
            }
        }
    }
}
