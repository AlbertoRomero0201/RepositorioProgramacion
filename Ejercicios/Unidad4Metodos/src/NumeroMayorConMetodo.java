import java.util.Scanner;

public class NumeroMayorConMetodo {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int cantidadNumeros;
		
		System.out.println("cuantos numeros a introducir: ");
		
		cantidadNumeros = scanner.nextInt();
		
		int numeros[] = new int[cantidadNumeros];
		
		System.out.println("Introduzca " + numeros.length + " números: ");
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = scanner.nextInt();
		}
			
		int numeroMayor;
		
		numeroMayor = mayor(numeros);
		
		System.out.println("El numero mayor es: " + numeroMayor);
		
		scanner.close();
		
	}
	
	
	
	
	
	public static int mayor(int[] lista) {
		
		int mayor = lista[0];
		
		for (int i = 0; i < lista.length; i++) {
			if (lista[i] > mayor) {
				mayor = lista[i];
			}
		}
		
		return mayor;
	}
	
}