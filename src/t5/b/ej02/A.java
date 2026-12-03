package t5.b.ej02;

import java.util.Random;

public class A {
	static int numeroDeObjetos = 0;
	int identificador;
	
	public A() {
		A.numeroDeObjetos = A.numeroDeObjetos +1;
		this.identificador = new Random().nextInt(50);
	}
	
	static int numeroDeObjetos() {
		return A.numeroDeObjetos;
	}

}
