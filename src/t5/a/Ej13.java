package t5.a;

public class Ej13 {
	public static void main(String[] args) {
		for (int i=0;i<20;i++) {
			System.out.println(Math.random());
		}
	}
	
	public static int azar() {
		double numeroEntreCeroYUnoSinLlegarAUno = Math.random();
		double numeroEntreCeroYSeisSinLlegarASeis = numeroEntreCeroYUnoSinLlegarAUno * 6; // MUltiplico por seis
		int numeroEntreCeroYSeisSinLlegarASeisSinDecimales = (int)numeroEntreCeroYSeisSinLlegarASeis; // Quito decimales
		int numeroEntreUnoYSeisSinDecimales = numeroEntreCeroYSeisSinLlegarASeisSinDecimales + 1; // Sumo uno
		return numeroEntreUnoYSeisSinDecimales;
	}
}
