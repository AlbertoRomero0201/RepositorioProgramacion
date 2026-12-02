package Cadenas;

import java.util.*;

public class Ejercicio1 {

	public static void main(String[] args) {
			
		Scanner scanner = new Scanner(System.in);
		int posicion = 0;
		String frase;
		
		System.out.println("Introduce una frase, cada palabra se imprimirá independientemente: ");
		frase = scanner.nextLine();

		for (int i = 0; i < frase.length(); i++) {
			if((frase.charAt(i) == (' ')) && (frase.charAt(i+1) != ' ')){
				System.out.println(frase.substring(posicion, (i)));
				posicion = i+1;
			}else if(i == frase.length() - 1){
				System.out.println(frase.substring(posicion, (i + 1)));
			}
		}
		
		scanner.close();
	}

}
