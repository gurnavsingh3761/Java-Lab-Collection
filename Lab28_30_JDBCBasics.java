package labs;

import java.sql.*;

public class Lab28_30_JDBCBasics {
    public static void main(String[] args) {
        try {
            DBUtil.initialize();
            try (Connection con = DBUtil.getConnection();
                 Statement st = con.createStatement()) {
                st.executeUpdate("INSERT OR REPLACE INTO Student(id,name,course,marks) "
                        + "VALUES (1,'Asha','Java',88.5)");
                st.executeUpdate("INSERT OR REPLACE INTO Student(id,name,course,marks) "
                        + "VALUES (2,'Karan','Python',79)");
                try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                    while (rs.next())
                        System.out.printf("%d | %s | %s | %.2f%n",
                                rs.getInt("id"), rs.getString("name"),
                                rs.getString("course"), rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
