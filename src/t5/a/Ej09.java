package t5.a;

import java.lang.Math;
import java.util.Scanner;

public class Ej09 {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int x;
		int y;

		System.out.print("Introduce un número: ");
		x = scan.nextInt();
		
		System.out.println();

		System.out.print("Introduce otro número: ");
		y = scan.nextInt();

		
		int mayor =  Math.max( x , y ) ;

		System.out.println();
		System.out.println("El mayor de " + x + " y " + y + " es " + mayor);
		scan.close();
	}
}
