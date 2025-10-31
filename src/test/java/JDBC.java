import org.testng.annotations.Test;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JDBC {



        private static final String URL = "jdbc:mysql://localhost:10005/local?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
        private static final String USERNAME = "root";
        private static final String PASSWORD = "root";

        private Connection getConnection() throws SQLException {
            System.out.println("Attempting to connect to database...");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }


        @Test
        public void testSelectDataFromTable() {
            // Update example: set status to 'complete' and last_attempt_gmt to NOW for action_id = 15
            String sql = "UPDATE wp_actionscheduler_actions SET status = ?, last_attempt_gmt = ? WHERE action_id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "complete");
                ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
                ps.setInt(3, 15);

                int rows = ps.executeUpdate();
                System.out.println("Rows updated: " + rows);

                // Optional: read back the status to verify
                String newStatus = selectDataFromTable("select status from wp_actionscheduler_actions where action_id = 15");
                System.out.println("New status: " + newStatus);
            } catch (SQLException e) {
                System.err.println("SQL Error in test update: " + e.getMessage());
                e.printStackTrace();
            }
        }

        public String selectDataFromTable(String query) {

            String value="";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {

                ResultSetMetaData rsmd = rs.getMetaData();

                int columnCount = rsmd.getColumnCount();
                for (int i = 1; i <= columnCount; i++) {
                    // System.out.print(rsmd.getColumnLabel(i) + "\t");
                }

                System.out.println();
                while (rs.next()) {
                    for (int i = 1; i <= columnCount; i++) {
                        value = rs.getString(i);
                        System.out.print((value != null ? value : "NULL") + "\t");
                    }
                    System.out.println();
                }
            } catch (SQLException e) {
                System.err.println("SQL Error in SELECT operation: " + e.getMessage());
                e.printStackTrace();
            }
            return value;
        }


        // Execute a raw UPDATE query and return the affected rows count
        public int updateDataInTable(String updateQuery) {
            int rowsAffected = 0;
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {
                rowsAffected = pstmt.executeUpdate();
                System.out.println("UPDATE executed. Rows affected: " + rowsAffected);
            } catch (SQLException e) {
                System.err.println("SQL Error in UPDATE operation: " + e.getMessage());
                e.printStackTrace();
            }
            return rowsAffected;
        }
    @Test
    public void updateDataInTable() {
        int rows = updateDataInTable(
                "UPDATE wp_actionscheduler_actions " +
                        "SET status = 'complete', last_attempt_gmt = NOW() " +
                        "WHERE action_id = 15"
        );
        System.out.println("Rows affected: " + rows);

        String newStatus = selectDataFromTable(
                "SELECT status FROM wp_actionscheduler_actions WHERE action_id = 15"
        );
        System.out.println("New status: " + newStatus);
    }
























}
