package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    //Son static porque son constantes de clase, toda la aplicación utiliza el mismo driver, url, user y pasword.
    private static String DB_JDBC_DRIVER = "org.h2.Driver";
    private static String DB_URL = "jdbc:h2:tcp://localhost/~/mibase";
    private static String DB_USER = "sa";
    private static String DB_PASSWORD = "";

    //Es un método estático porque no necesito instanciarlo
    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DB_JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver JDBC de H2", e);
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
