package TalonarioConsola;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqlServerConexion {

    private final String user = "MIGUEL/megum";   // Su usuario
    private final String password = "Password3eca1";   // Su contraseña
    private final String url = "jdbc:sqlserver://localhost:1433;databaseName=Talonario;encrypt=false";
    private final String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private Connection con = null;

    public Connection getConexion() throws SQLException {  // Metodo para devolver la conexion
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(this.url, this.user, this.password);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
        }
        return con;
    }

    public void close() {  // metodo para cerrar la conexion
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(SqlServerConexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}