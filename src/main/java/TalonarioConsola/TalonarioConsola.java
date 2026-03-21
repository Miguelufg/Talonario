package TalonarioConsola;

public class TalonarioConsola {

	 public static void main(String[] args) {
	        // TODO Auto-generated method stub

	        System.out.println("hola");

	        Talonario talonario = new Talonario();
	        talonario.setId(1);
	        talonario.setCarnet("SS108608");
	        talonario.setDescripcion("Matricula, Cuota 1");
	        talonario.setFecha("10-01-2026");
	        talonario.setEstado("A");

	        talonario.guardar(talonario);
	    }
	
}
