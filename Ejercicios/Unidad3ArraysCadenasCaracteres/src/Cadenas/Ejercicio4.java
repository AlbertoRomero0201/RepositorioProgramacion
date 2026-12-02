package Cadenas;

import java.util.*;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		String frase;
		int numeroA = 0;
		int numeroE = 0;
		int numeroI = 0;
		int numeroO = 0;
		int numeroU = 0;
		char letra;
		
		System.out.println("Introduzca una frase: ");
		frase = scanner.nextLine();

		for (int i = 0; i < frase.length(); i++) {
			letra = (frase.toUpperCase()).charAt(i);
			switch (letra) {
			case 'A':
				numeroA++;
				break;
			case 'E':
				numeroE++;
				break;
			case 'I':
				numeroI++;
				break;
			case 'O':
				numeroO++;
				break;
			case 'U':
				numeroU++;
				break;
			}
			
		}
		
		System.out.println("Se ha detectado un total de \n" + numeroA + " Letras A \n" + numeroE + " Letras E \n" + numeroI + " Letras I\n" + numeroO + " Letras O\n" + numeroU + " Letras U");
		
		
		
		scanner.close();
	}

}
