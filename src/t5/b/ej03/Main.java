package t5.b.ej03;

public class Main {
	public static void main(String[] args) {
		CestaCompra c1;
		
		c1 = new CestaCompra(10,10);
		System.out.println( "Naranja: "+ c1.getN().getPeso()  );
		System.out.println( "Limón: "+ c1.getL().getPeso()  );
		
		c1 = new CestaCompra(50,70);
		System.out.println( "Naranja: "+ c1.getN().getPeso()  );
		System.out.println( "Limón: "+ c1.getL().getPeso()  );
		
		/*
		CestaCompra cestaCompra = new CestaCompra();
		cestaCompra.comerFruta();
		*/
		/*
		// Método alternativo para comer fruta si atributos NO private
		cestaCompra.n.comer();
		cestaCompra.l.comer();
		*/
		
		/* 
		// Método alternativo para comer fruta si atributos private
		cestaCompra.getN().comer();
		cestaCompra.getL().comer();
		*/
	}
}
