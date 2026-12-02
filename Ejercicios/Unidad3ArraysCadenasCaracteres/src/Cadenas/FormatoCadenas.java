package Cadenas;

import java.util.*;

public class FormatoCadenas {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce un número: ");
		int numero1 = scanner.nextInt();
		System.out.println("Introduce un segundo número: ");
		int numero2 = scanner.nextInt();
		
		double division = (double)numero1 / (double)numero2;
		
		System.out.printf("El resultado de dividir %d entre %d es %.2f", numero1, numero2, division);
		
		scanner.close();
	}

}
