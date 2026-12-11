package labs;

import java.sql.*;

public class Lab47_49_TransactionHandling {
    public static void main(String[] args) throws SQLException {
        DBUtil.initialize();
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try {
                // Demo: transfer 10 marks from student 1 to student 2.
                try (PreparedStatement debit = c.prepareStatement(
                        "UPDATE Student SET marks=marks-10 WHERE id=? AND marks>=10");
                     PreparedStatement credit = c.prepareStatement(
                        "UPDATE Student SET marks=marks+10 WHERE id=?")) {
                    debit.setInt(1,1);
                    int debited = debit.executeUpdate();
                    if (debited != 1) throw new SQLException("Debit failed: student 1 missing/insufficient marks");
                    credit.setInt(1,2);
                    int credited = credit.executeUpdate();
                    if (credited != 1) throw new SQLException("Credit failed: student 2 not found");
                }
                c.commit();
                System.out.println("Transaction committed.");
            } catch (SQLException ex) {
                c.rollback();
                System.out.println("Transaction rolled back.");
                System.out.println("SQLState: " + ex.getSQLState()
                        + ", Error code: " + ex.getErrorCode()
                        + ", Message: " + ex.getMessage());
            } finally {
                c.setAutoCommit(true);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
