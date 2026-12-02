import java.util.*;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce dos números, te diré cual es menor: ");
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		
		System.out.println("el menor es: " + minimo(a, b));

		scanner.close();
	}

	
	
	public static int minimo(int a, int b) {
		int minimo;
		if (a >= b) {
			minimo = b;
		}else {
			minimo = a;
		}
		return minimo;
	}
}
