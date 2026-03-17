package ss13_kha5.moviesConnectionDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class MovieConnectionDB {
    private static final String DRIVER =  "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/ss13_kha5";
    private static final String USER = "root";
    private static final String PASS = "nhokuccu123";


    public static Connection  getConnection() {
        Connection conn = null;
        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL,USER,PASS);
        } catch (Exception e) {
            e.printStackTrace();
        }
            return conn;
    }
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
