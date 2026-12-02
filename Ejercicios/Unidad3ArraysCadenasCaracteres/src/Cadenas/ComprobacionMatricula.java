package Cadenas;

import java.util.*;

public class ComprobacionMatricula {

	public static void main(String[] args) {
		
		String matricula;
		Scanner scanner = new Scanner(System.in);
		
		do{System.out.print("Introduzca una matrícula (formato 0000AAA): ");
			matricula = scanner.nextLine();
			matricula = matricula.toUpperCase();
		}while(!matricula.matches("[0-9]{4}+[A-Z]{3}"));
		
		System.out.print("se ha introducido: " + matricula);
		
		scanner.close();
	}
}