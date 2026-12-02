import java.util.*;

public class Ejercicio3 {

	public static void main(String[] argas) {
		
		Scanner scanner = new Scanner(System.in);
		
		int lista[] = new int[10];
		int suma = 0;
		
		for (int i = 0; i < 10; i++) {
			System.out.println("Introduzca un numero: ");
			lista[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < 10; i++) {
			suma += (lista[i]);
		}
		
		System.out.println("el total de los numeros es: " + suma);
		
		scanner.close();
	}
}
