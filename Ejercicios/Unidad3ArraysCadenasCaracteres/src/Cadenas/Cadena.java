package Cadenas;

/*
	Objetivo: Operaciones con cadenas
	Nombre: Alberto Romero Melendez
	Fecha: 04/11/2026
*/
import java.util.*;

public class Cadena {

	public static void main(String[] args) {
		/*
		Scanner scanner = new Scanner(System.in);
		
		String Cadena;
		
		do{
			System.out.println("Introduce una cadena, acaba escribiendo 'fin': ");
		
			Cadena = scanner.nextLine();
			
			System.out.println("Los caracteres presentes en las posiciones pares son: ");
			
			for (int i = 0; i < Cadena.length(); i += 2) {
				System.out.print(Cadena.charAt(i) + " ");
			}
			
		}while(Cadena.equalsIgnoreCase("fin"));
		
		scanner.close();
		*/
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce una cadena: ");
		String cadena = scanner.nextLine();
		System.out.println("introduce una posición inicial: ");
		int Inicial = scanner.nextInt();
		System.out.println("introduce una segunda posicion: ");
		int Final = scanner.nextInt();
		
		String subCadena = cadena.substring(Inicial, Final);
		
		System.out.println("la subcadena es: " + subCadena);
	
		scanner.close();
	}

}
