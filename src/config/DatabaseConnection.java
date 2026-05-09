package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

  private static final String HOST = "localhost";
  private static final String PORT = "3306";
  private static final String DB = "penjualan";
  private static final String USER = "root";
  private static final String PASS = "";

  public static Connection getConnection() throws SQLException {

    String url = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB
        + "?useSSL=false&serverTimezone=UTC";

    return DriverManager.getConnection(url, USER, PASS);
  }

}
