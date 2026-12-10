package t5.b.ej12;

public class Main {
	private static void carlosEsInaudito() {
		// Carlos ==> C a rlos
		Letras l = new Letras("C");
		l.p("rlos");
		
		// es 
		Letras.q();
		
		// inaudito ==> in a udito 
		/*
		// Método 1. Creando un nuevo objeto 
		Letras l2 = new Letras("in");
		l2.p("udito");
		*/
		
		/*
		 //Método 2. Reutilizando el objeto "l"
		 */
		l.setCadena("in");
		l.p("udito");

	}
	
	private static void carlosEsInaudito2() {
		Letras l = new Letras("C");
		l.p("rlos es inaudito");
	}

	private static void pepeEsInaudito() {
		Letras l = new Letras("Pepe");
		l.p("");
		Letras.q();
		l.setCadena("in");
		l.p("udito");
		
	}
	
	private static void papaEsInaudito() {
		Letras l = new Letras("P");
		l.p("pa");
		Letras.q();
		l.setCadena("in");
		l.p("udito");
		}
	
	public static void main(String[] args) {
		carlosEsInaudito();
		System.out.println("\n=============\n");
		carlosEsInaudito2();
		System.out.println("\n=============\n");
		pepeEsInaudito();
		System.out.println("\n=============\n");
		papaEsInaudito();

	}
}
