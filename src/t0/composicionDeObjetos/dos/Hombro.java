package t0.composicionDeObjetos.dos;

public class Hombro {
	private Brazo b;
	
	public Hombro() {
		this.b = new Brazo();
	}
	
	public void mover() {
		//System.out.println("Moviendo hombro");
		this.b.mover();
	}
}
