import java.util.*;

public class Ejercicio2 {

	public static void main(String[] argas) {
		
		Scanner scanner = new Scanner(System.in);
		
		int lista[] = new int[10];
		
		for (int i = 0; i < 10; i++) {
			System.out.println("Introduzca un numero: ");
			lista[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < 10; i++) {
			System.out.println(lista[i]);
		
		}
		scanner.close();
	}
}
