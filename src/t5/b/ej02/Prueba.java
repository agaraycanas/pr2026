package t5.b.ej02;

import java.util.Random;

public class Prueba {
	public static void main(String[] args) {
		Random r = new Random();
		int n = r.nextInt(100) + 1;
		System.out.println(n + " objetos a crear");
		for (int i = 0; i < n; i++) {
			new A();
		}
		System.out.println(A.numeroDeObjetos() + " objetos creados");
	}

}
