package TalonarioConsola.services;
import java.util.List;

public interface ITalonarioService {

	public boolean guardar(Talonario talonario); // Guardar talonario
    public Talonario recuperar(Talonario talonario); // Recuperar talonario
    public List<Talonario> recuperarTalonarios(); // Recuperar lista de talonarios
    public boolean modificar(Talonario talonario); // Modificar talonario
    public boolean eliminar(Talonario talonario); // Eliminar talonario
	
	
}
