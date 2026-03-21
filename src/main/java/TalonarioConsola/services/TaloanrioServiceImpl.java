package TalonarioConsola.services;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLDataException;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class TaloanrioServiceImpl {

	 @Override
	    public boolean guardar(Talonario talonario) {
	        boolean hecho = false;
	        ConexionMySQL conexion = new ConexionMySQL();
	        Connection con = null;
	        PreparedStatement ps = null;

	        // OJO: en tu código original la sentencia tenía 3 columnas,
	        // pero estabas intentando insertar 4 valores.
	        String sql = "INSERT INTO estudiante(carnet, nombres, descripcion, estado) VALUES (?,?,?,?)";

	        try {
	            con = conexion.getConexion();
	            ps = con.prepareStatement(sql);

	            ps.setString(1, talonario.getCarnet());
	            ps.setString(2, talonario.getDescripcion()); // aquí deberías mapear a 'nombres'
	            ps.setString(3, talonario.getFecha());       // aquí deberías mapear a 'apellidos'
	            ps.setString(4, talonario.getEstado());      // nuevo campo 'estado'

	            ps.executeUpdate();
	            hecho = true;

	        } catch (SQLException e) {
	            System.out.println("Error al guardar: " + e.getMessage());
	        } finally {
	            try {
	                if (ps != null) ps.close();
	                if (con != null) con.close();
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        }
	        return hecho;
	    }
	
	
}
