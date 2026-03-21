package TalonarioConsola;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MySqlConexion {

    private final String user = "root";   // Tu usuario de MySQL
    private final String password = "Password3eca1";   // Tu contraseña de MySQL
    private final String url = "jdbc:mysql://localhost:3306/Talonario?useSSL=false&serverTimezone=UTC";
    private final String driver = "com.mysql.cj.jdbc.Driver";
    private Connection con = null;

    public Connection getConexion() throws SQLException {  // Método para devolver la conexión
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(this.url, this.user, this.password);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexión: " + e);
        }
        return con;
    }

    public void close() {  // Método para cerrar la conexión
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(MySqlConexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
