package t5.b.ej01;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		boolean terminar = false;
		Scanner s = new Scanner(System.in);
		
		while (!terminar) {
			System.out.print("Introduce un nombre: ");
			String nombre = s.nextLine();
			
			if ( nombre.equals( "." ) ) {
				Persona x = new Persona();
				x.saludar();
			}
			else if ( nombre.equals("s")) {
				terminar = true;
			}
			else {
				Persona x = new Persona(nombre);
				x.saludar();
			}
		}
		
		System.out.println("FIN");
	}
}
