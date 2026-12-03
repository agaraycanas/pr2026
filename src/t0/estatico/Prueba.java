package t0.estatico;

public class Prueba {
	public static void main(String[] args) {
		// Crear UNA persona llamada Pepe de nacionalidad española.
		Persona p1 = new Persona();
		p1.nombre = "Pepe";
		p1.nacionalidad = "Española";
		
		// Crear OTRA persona llamada Piero de nacionalidad italiana.
		Persona p2 = new Persona();
		p2.nombre = "Piero";
		p2.nacionalidad= "Italiana";
		
		// Mostrar su información de la primera persona
		// Mostrar su información de la segunda persona
		System.out.println( p1.nombre + " / " + p1.nacionalidad);
		System.out.println( p2.nombre + " / " + p2.nacionalidad);
			
	}
}
