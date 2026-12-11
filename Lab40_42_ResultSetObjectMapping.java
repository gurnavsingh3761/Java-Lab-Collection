package labs;

import java.sql.*;
import java.util.*;

public class Lab40_42_ResultSetObjectMapping {
    static class Student {
        int id; String name, course; double marks;
        Student(int id, String name, String course, double marks) {
            this.id=id; this.name=name; this.course=course; this.marks=marks;
        }
        public String toString() {
            return id + " | " + name + " | " + course + " | " + marks;
        }
    }
    public static void main(String[] args) {
        try { DBUtil.initialize(); } catch (SQLException e) { e.printStackTrace(); return; }
        List<Student> students = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM Student")) {
            while (r.next()) {
                students.add(new Student(r.getInt("id"), r.getString("name"),
                        r.getString("course"), r.getDouble("marks")));
            }
            students.forEach(System.out::println);
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
