package t5.b.ej15;

class A extends B {
	public void ma() {
		System.out.println("MA");
	}
}

class B extends C {
	public void mb() {
		System.out.println("MB");
	}
}

class C {
	public void mc() {
		System.out.println("MC");
	}
}

public class Main {
	public static void main(String[] args) {
		C misterio = new A();
		if ( misterio instanceof A ) {
			System.out.println("SI");
		}
		else {
			System.out.println("NO");
		}
	}
}
