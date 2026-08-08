package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=AdminVentas;"
            + "encrypt=false;"
            + "trustServerCertificate=true";

    private static final String USER = "sa";

    private static final String PASSWORD = "12345";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println(
                    "Conexion exitosa con SQL Server"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error de conexion: "
                    + e.getMessage()
            );
        }

        return conexion;
    }
}