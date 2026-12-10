package t0.disfraces;

public class Main {
	public static void main(String[] args) {
		A b = new B();
		((B)b).mb();
		b.ma();
		
		
		System.out.println("==============");
		
		A a = new A();
		((B)a).mb();
	}
}
