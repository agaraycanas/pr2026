package t5.a;

import java.util.Arrays;
import java.util.Random;

/**
 * 1. Crear un array de enteros (de frecuencias), de tamaño numeroDeCaras+1
 * 2. En bucle hacer numeroDeTiradas tiradas y en cada vuelta acumular un "+1" en el índice que representa a la cara que ha salido
 * 3. Recorrer el array desde el índice 1, hasta numeroDeCaras mostrando las frecuencias de cada cara.
 */
public class Ej14 {
	public static void main(String[] args) {

		int numeroDeTiradas = Integer.parseInt(args[0]);
		int numeroDeCaras 	= Integer.parseInt(args[1]);
		
		int[] frecuencia = new int[ numeroDeCaras+1 ];

		System.err.println(Arrays.toString(frecuencia));
		for (int i = 0; i < numeroDeTiradas; i++) {
			int numeroAlAzar = azar(numeroDeCaras);
			frecuencia[numeroAlAzar] ++;
		}
		System.err.println(Arrays.toString(frecuencia));
	}

	public static int azar(int n) {
		Random x = new Random();
		return x.nextInt(n) + 1;
	}
}
