import java.util.*;

public class Ejercicio9 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int a, b, c;
		
		System.out.println("Introduzca 3 números: ");
		a = scanner.nextInt();
		b = scanner.nextInt();
		c = scanner.nextInt();
		
		System.out.println("El menor es: " + Menor(a, Menor(b, c)));
		
		scanner.close();
	}
	
	
	
	
	
	public static int Menor(int a, int b) {
		int menor;
		
		if(a > b) {
			menor = b;
		}else {
			menor = a;
		}
		
		return menor;
	}
}
