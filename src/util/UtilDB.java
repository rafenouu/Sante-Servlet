package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UtilDB {

    private static final String URL = "jdbc:mysql://localhost:3306/_sante";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private UtilDB() {
    }

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void closeResultSet(ResultSet rs) throws Exception {
        if (rs != null && !rs.isClosed()) {
            rs.close();
        }
    }

    public static void closePreparedStatement(PreparedStatement ps) throws Exception {
        if (ps != null && !ps.isClosed()) {
            ps.close();
        }
    }

    public static void closeConnection(Connection conn) throws Exception {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }
    }

    public static void closeAll(Connection conn, PreparedStatement ps, ResultSet rs) throws Exception {
        closeResultSet(rs);
        closePreparedStatement(ps);
        closeConnection(conn);
    }
}
