package utils;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class CF {
    static Properties pro = new Properties();

    static {
        try {
            pro.load(new FileReader("cfg/db.properties"));
            Class.forName(pro.getProperty("m.driver"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //获取连接
    public static Connection getConn() throws SQLException {
        return DriverManager.getConnection(
                pro.getProperty("m.url"),
                pro.getProperty("m.username"),
                pro.getProperty("m.password")
        );
    }

    public static void main(String[] args) throws SQLException {
        System.out.println(getConn());
    }
}
