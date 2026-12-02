package Cadenas;

import java.util.*;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		String frase1, frase2;
		
		System.out.print("Introduzca una frase: ");
		frase1 = scanner.nextLine();
		System.out.print("Por favor, vuelva a introducir la frase: ");
		frase2 = scanner.nextLine();
		
		if (frase1.equals(frase2)) {
			System.out.println("Las frases son iguales");
		}else if(frase1.equalsIgnoreCase(frase2)){
			System.out.println("Las frases son iguales, pero algunas letras estan en mayuscula en solo una de ellas");
		}else {
			System.out.println("Las frases no son iguales");
		}
		
		scanner.close();
		
	}

}
