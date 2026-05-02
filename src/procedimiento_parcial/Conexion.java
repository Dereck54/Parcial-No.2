package procedimiento_parcial;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3306/parcial2?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Navia123";

    public static Connection getConexion() throws SQLException {
        try {
            if (conn == null || conn.isClosed()) {
                // Registrar el driver (opcional en versiones modernas de JDBC)
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = (Connection) DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Conexión exitosa");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}