import java.util.*;
public class Ejercicio20 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		int numero;
		
		do {
		System.out.print("Introduce un número e imprimiré su tabla de mutliplicar (introduce 0 para salir): ");
		numero = scanner.nextInt();
		Tabla(numero);
		
		}while(numero != 0);
		
		scanner.close();
	}
	
	
	
	
	
	
	public static void Tabla(int a) {
		
		if(a != 0) {
			System.out.println("TABLA DEL " + a);
			
			for (int i = 1; i < 11; i++) {
				System.out.println(i + " x " + a + " = " + "\t" + i * a);
			}
		}
		
	}
}
