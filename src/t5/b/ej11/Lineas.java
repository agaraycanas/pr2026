package t5.b.ej11;

public class Lineas {
	private String simbolo;
	
	public Lineas() {
		this.simbolo = "X";
	}
	
	public Lineas(String simbolo) {
		this.simbolo = simbolo;
	}
	
	public void linea( int numVeces) {
		for (int i=0;i<numVeces;i++) {
			System.out.print(this.simbolo);
		}
		System.out.println();
	}
	
	public void linea( int numeroEspacios, int numeroAsteriscos) {
		for (int i=0;i<numeroEspacios;i++) {
			System.out.print(" ");
		}
		for (int i=0;i<numeroAsteriscos;i++) {
			System.out.print(this.simbolo);
		}
		System.out.println();
	}
}
