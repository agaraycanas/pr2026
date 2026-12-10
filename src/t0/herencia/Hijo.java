package t0.herencia;

public class Hijo extends Padre {
	
	public Hijo() {
		
		System.out.println("Constructor de Hijo");
		super();
	}
	
	public void despedirse() {
		
		System.out.println("Me piro");
		super.despedirse();
		
	}
	
	public void algo() {
		System.out.println("ALGO");
	}
}
