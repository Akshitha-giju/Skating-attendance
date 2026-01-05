package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/skating_attendance",
                "root",
                "Mysql_Pass"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
