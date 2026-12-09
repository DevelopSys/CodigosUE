package database;

import lombok.Getter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private static Connection connection;

    public static Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {
            createConnection();
        }

        return connection;
    }

    private static void createConnection() throws SQLException {

        connection = DriverManager
                .getConnection("jdbc:mysql://localhost:3306/acceso_datos_tienda",
                        System.getenv("DB_USER"),
                        System.getenv("DB_PASS"));
    }

}
