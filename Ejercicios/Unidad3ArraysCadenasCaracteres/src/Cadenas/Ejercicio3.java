package Cadenas;

import java.util.*;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos los datos
		System.out.println("Por favor, introduzca su nombre: ");
		String nombre = scanner.nextLine();
		System.out.println("Por favor, introduzca su primer apellido: ");
		String apellido1 = scanner.nextLine();
		System.out.println("Por favor, introduzca su segundo apellido: ");
		String apellido2 = scanner.nextLine();
	
		//Todo a mayusculas
		nombre = nombre.toUpperCase();
		apellido1 = apellido1.toUpperCase();
		apellido2 = apellido2.toUpperCase();
		
		//Creamos el usuario
		String UsuarioIdea = nombre.substring(0, 3) + apellido1.substring(0, 3) + apellido2.substring(0, 3);
		
		UsuarioIdea.toLowerCase();
		
		//Lo imprimimos
		System.out.println("Tu nuevo usuario en Educaand es: " + UsuarioIdea);
	
		scanner.close();
		
	}

}
