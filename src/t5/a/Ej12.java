package t5.a;

import java.util.Random;

public class Ej12 {
	public static void main(String[] args) {

		int numeroDeTiradas = Integer.parseInt(args[0]);
		int numeroDeCaras = Integer.parseInt(args[1]);

		for (int i = 0; i < numeroDeTiradas; i++) {
			System.out.print(azar(numeroDeCaras) + ".");
		}
	}

	public static int azar(int numeroDeCaras) {
		Random x = new Random();
		return x.nextInt(numeroDeCaras) + 1;
	}
}
