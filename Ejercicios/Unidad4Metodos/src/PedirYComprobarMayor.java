/*import java.util.*;

public class PedirYComprobarMayor {

	public static void main(String[] args) {
		
		int a,b,c,d;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Introduzca cuatro números: ");
		a = scanner.nextInt();
		b = scanner.nextInt();
		c = scanner.nextInt();
		d = scanner.nextInt();
		
		if (a > b && a > c && a > d) {
			System.out.println("El mayor es " + a);
		}else if (b > a && b > c && b > d) {
			System.out.println("El mayor es " + b);
		}else if (c > a && c > b && c > d){
			System.out.println("El mayor es " + c);
		}else {
			System.out.println("El mayor es " + d);
		}
		
		scanner.close();
		
	}
	
}
*/

import java.util.*;

public class PedirYComprobarMayor {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int cantidadNumeros;
		
		System.out.println("cuantos numeros a introducir: ");
		
		cantidadNumeros = scanner.nextInt();
		
		int numeros[] = new int[cantidadNumeros];
		
		System.out.println("Introduzca" + numeros.length + " números: ");
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = scanner.nextInt();
		}
			
		int numeroMayor = numeros[0];
		
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] > numeroMayor) {
				numeroMayor = numeros[i];
			}
		}
		
		System.out.println("El numero mayor es: " + numeroMayor);
		
		scanner.close();
		
	}
	
}
