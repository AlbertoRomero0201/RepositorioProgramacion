import java.util.*;

public class Ejercicio5 {

	public static void main(String[] argas) {
		
		Scanner scanner = new Scanner(System.in);
		
		double lista[] = new double[20];
		double sumaPositivos = 0;
		double sumaNegativos = 0;
		
		System.out.println("Introduzca 20 numeros: ");
		
		for (int i = 0; i < 20; i++) {
			lista[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < 20; i++) {
			double tempNum = (lista[i]);
			
			if (tempNum < 0) {
				sumaNegativos += tempNum;
			}else if(tempNum >= 0) {
				sumaPositivos += tempNum;
			}else {System.out.println();}
		}
		
		System.out.println("los numeros positivos suman: " + sumaPositivos);
		System.out.println("los numeros negativos suman: " + sumaNegativos);
		
		scanner.close();
	}
}
