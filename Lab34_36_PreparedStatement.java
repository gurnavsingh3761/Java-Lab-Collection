package labs;

import java.sql.*;
import java.util.Scanner;

public class Lab34_36_PreparedStatement {
    public static void main(String[] args) throws SQLException {
        DBUtil.initialize();
        String insert = "INSERT OR REPLACE INTO Student(id,name,course,marks) VALUES(?,?,?,?)";
        String search = "SELECT * FROM Student WHERE id = ?";
        String update = "UPDATE Student SET marks = ? WHERE id = ?";
        try (Connection con = DBUtil.getConnection(); Scanner in = new Scanner(System.in)) {
            try (PreparedStatement ps = con.prepareStatement(insert)) {
                ps.setInt(1, 3); ps.setString(2, "Meena");
                ps.setString(3, "Database"); ps.setDouble(4, 91);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement(search)) {
                ps.setInt(1, 3);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) System.out.println(rs.getString("name")
                            + " has marks " + rs.getDouble("marks"));
                }
            }
            try (PreparedStatement ps = con.prepareStatement(update)) {
                ps.setDouble(1, 96); ps.setInt(2, 3);
                System.out.println("Updated rows: " + ps.executeUpdate());
            }
            System.out.println("PreparedStatement binds values safely; avoid building SQL "
                    + "by concatenating user input.");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
