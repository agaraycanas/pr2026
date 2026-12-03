package t0.composicionDeObjetos;

public class Persona {
	private String nombre;
	Coche coche;
	
	Persona(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


}
