import java.util.*;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce tu edad");
		int edad = scanner.nextInt();
		
		if (esMayorEdad(edad)) {
			System.out.println("eres mayor de edad");
		}else {
			System.out.println("eres menor de edad");
		}
		
		scanner.close();
		
	}

//_______________________________________________________________________
	
	public static boolean esMayorEdad(int a) {
		boolean x;
		if (a >= 18) {
			x = true;
		}else {
			x=false;
		}
		return x;
	}
	
	
	
}
