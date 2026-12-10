package t5.b.ej01;

import java.util.Random;

public class Persona {
	String		nombre;
	int			numeroDeLaSuerte;

	Persona(String nombre) {
		this.nombre = nombre;
		this.calcularNumeroDeLaSuerte();
	}

	Persona() {
		this.nombre = "Anónimo";
		this.calcularNumeroDeLaSuerte();
	}
	
	void calcularNumeroDeLaSuerte() {
		Random r = new Random();
		this.numeroDeLaSuerte = r.nextInt(10) + 1;
	}

	void saludar() {
		System.out.println("Hola, soy " + this.nombre + " y mi número de la suerte es " + this.numeroDeLaSuerte);
	}
}
