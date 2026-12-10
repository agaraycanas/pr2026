package t0.composicionDeObjetos.uno;

public class Main {
	public static void main(String[] args) {
		Persona p = new Persona("Pepe");
		System.out.println(  p.getNombre() );
		//p.nombre = "Juan";
		p.setNombre("Juan");
		System.out.println(  p.getNombre() );
		p.setNombre("Ana");
		System.out.println(  p.getNombre() );
	}
}

/*
MODOS de ACCESO ( de más restrictivo a menos restrictivo)

- private
- (package ó default)
- protected
- public
*/