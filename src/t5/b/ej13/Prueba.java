package t5.b.ej13;

public class Prueba {
	// Pérez Manzano Santos Borreguero
	public static void main(String[] args) {
		Persona padre = new Persona("YYYYY", "Pérez", "Santos");
		Persona madre = new Persona("XXXXX", "Manzano", "Borreguero");
		Persona.mostrarApellidos(madre,padre);
	}
}
