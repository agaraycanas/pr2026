package t5.a;

import java.util.Random;

public class Ej11 {
	public static void main(String[] args) {
		Random x = new Random();
		int n = Integer.parseInt(  args[0] );
		int dado;
		
		for (int i = 0; i < n; i++) {
			dado = x.nextInt(6) + 1;
			System.out.print(dado+".");
		}
	}
}
