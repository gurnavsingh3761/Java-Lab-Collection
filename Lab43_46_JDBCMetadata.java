package labs;

import java.sql.*;

public class Lab43_46_JDBCMetadata {
    public static void main(String[] args) throws SQLException {
        DBUtil.initialize();
        try (Connection c = DBUtil.getConnection()) {
            DatabaseMetaData db = c.getMetaData();
            System.out.println("Database product: " + db.getDatabaseProductName());
            System.out.println("Database version: " + db.getDatabaseProductVersion());
            System.out.println("JDBC driver: " + db.getDriverName());
            System.out.println("Driver version: " + db.getDriverVersion());

            try (Statement s = c.createStatement();
                 ResultSet r = s.executeQuery("SELECT * FROM Student")) {
                ResultSetMetaData md = r.getMetaData();
                System.out.println("Column count: " + md.getColumnCount());
                for (int i = 1; i <= md.getColumnCount(); i++)
                    System.out.println(md.getColumnName(i) + " | "
                            + md.getColumnTypeName(i) + " | table="
                            + md.getTableName(i));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
