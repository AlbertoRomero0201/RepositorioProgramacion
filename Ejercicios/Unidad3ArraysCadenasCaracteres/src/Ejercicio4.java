import java.util.*;

public class Ejercicio4 {

	public static void main(String[] argas) {
		
		Scanner scanner = new Scanner(System.in);
		
		int lista[] = new int[10];
		
		System.out.println("Introduzca 10 numeros: ");
		
		for (int i = 0; i < 10; i++) {
			lista[i] = scanner.nextInt();
		}
		
		double menor = lista[0];
		double mayor = lista[0];
		
		for (int i = 0; i < 10; i++) {
			int num = lista[i];
			if (num < menor) {
				menor = num ;
			}else if(num > mayor) {
				mayor = num;
			}else {System.out.println();}
		}
		
		System.out.println("el mayor de los numeros es: " + mayor + " y el menor es: " + menor);
		
		scanner.close();
	}
}
