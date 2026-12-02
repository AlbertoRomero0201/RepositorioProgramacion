package Cadenas;

import java.util.*;

public class Ejercicio5 {

	public static void main(String[] args) {
			
		Scanner scanner = new Scanner(System.in);
		int contador = 0;
		String fraseSinEspacios = " ";
		
		System.out.println("Introduce una sentencia");
		String frase = scanner.nextLine();
		
		for (int i = 0; i < frase.length(); i++) {
			if(fraseSinEspacios == " " && frase.charAt(i) != ' ') {
				fraseSinEspacios = frase.substring(i, (i + 1));
			}else if( frase.charAt(i) != ' ') {
				fraseSinEspacios += frase.charAt(i);
			}
			
		}
		
		for (int i = 0; i < fraseSinEspacios.length(); i++) {
			if ((fraseSinEspacios.toLowerCase().charAt(i)) == fraseSinEspacios.toLowerCase().charAt(fraseSinEspacios.length() - (i +1))) {
				contador++;
			}
			
			if (contador == fraseSinEspacios.length()) {
				System.out.println("La frase es un palídromo");
			}else if(i == (fraseSinEspacios.length() - 1)) {
				System.out.println("La frase no es un palíndromo");
			}
		}
		
		scanner.close();
		
	}

}
