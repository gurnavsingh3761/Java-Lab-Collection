package labs;

import java.sql.*;

public final class DBUtil {
    private static final String URL = "jdbc:sqlite:lab_students.db";
    private DBUtil() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() throws SQLException {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student ("
                    + "id INTEGER PRIMARY KEY, name TEXT NOT NULL, "
                    + "course TEXT NOT NULL, marks REAL NOT NULL)");
        }
    }
}
