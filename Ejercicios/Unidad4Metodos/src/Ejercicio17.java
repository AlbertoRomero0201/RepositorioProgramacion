import java.util.*;

public class Ejercicio17 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		double numero;
		
		do {
			
		System.out.print("Introduce un número entero, te diré si es primo o no (introduzca un 0 para salir): ");
		numero = scanner.nextInt();
		
		EsPrimo(numero);
		
		}while(numero != 0);
		
		scanner.close();
	}
	
	
	
	
	
	public static void EsPrimo(double a) {
		
		int divisores = 0;
		
		if(a > 0) {
			for (int i = 0; i <= a; i++) {
				if(a % (a - i) == 0) {
					divisores++;
				}
			}
		}else if (a < 0) {
			for (int i = 0; i >= a; i--) {
				if(a % (a - i) == 0) {
					divisores++;
				}
			}
		}
		
		if (divisores == 2) {
			System.out.println("es primo");
		}else if (divisores == 0){
			System.out.println("");
		}else {
			System.out.println("no es primo");
		}
		
	}
	
}
