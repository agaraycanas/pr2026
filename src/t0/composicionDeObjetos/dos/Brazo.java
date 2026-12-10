package t0.composicionDeObjetos.dos;

public class Brazo {
	private Mano m;
	
	public Brazo() {
		this.m = new Mano();
	}
	
	public void mover() {
		//System.out.println("Moviendo mano");
		this.m.saludar();
	}
}
