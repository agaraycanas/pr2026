package t0.herencia;

public class Main {

	public static void main(String[] args) {
		// Crear un padre y que salude
		Padre p = new Padre();
		p.saludar();
		p.despedirse();
		
		System.out.println("============");

		// Crear un hijo y que salude
		Hijo h = new Hijo();
		h.saludar();
		h.despedirse();
		h.cantar();
	}

}
