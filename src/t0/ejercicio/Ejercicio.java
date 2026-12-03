package t0.ejercicio;

public class Ejercicio {

	public static void main(String[] args) {
		// Programa recorra 1 al 30 con for.
		// PRograma muestra sólo pares y que no sean divisibles por 5
		// Utiliza una sentencia condicional if con ! o el módulo adecuado
		// para filtrar los números

		for (int i = 1; i <= 30; i++) {
			if (!(i % 2 == 1) && (!(i % 5 == 0))) {
				System.out.println(i);
			}
		}
	}
}
