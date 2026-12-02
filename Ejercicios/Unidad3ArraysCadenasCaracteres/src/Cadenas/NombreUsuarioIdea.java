package Cadenas;

import java.util.*;

public class NombreUsuarioIdea {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos los datos
		System.out.println("Por favor, introduzca su nombre: ");
		String nombre = scanner.nextLine();
		System.out.println("Por favor, introduzca su primer apellido: ");
		String apellido1 = scanner.nextLine();
		System.out.println("Por favor, introduzca su segundo apellido: ");
		String apellido2 = scanner.nextLine();
		System.out.println("Finalmente, introduzca su DNI: ");
		String DNI = scanner.nextLine();
	
		//Creamos el usuario
		String UsuarioIdea = nombre.charAt(0) + apellido1.substring(0, 3) + apellido2.substring(0, 3) + DNI.substring(5, 8);
		
		UsuarioIdea.toLowerCase();
		
		//Lo imprimimos
		System.out.println("Tu nuevo usuario en Educaand es: " + UsuarioIdea);
	
		scanner.close();
		
	}

}
