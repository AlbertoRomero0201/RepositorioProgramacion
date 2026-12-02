import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduzca 2 números, se multiplicarán: ");
		
		double a = scanner.nextDouble();
		double b = scanner.nextDouble();
		
		System.out.println("resultado : " + multiplica(a, b));
		
		scanner.close();
		
	}
	
	
	
	public static double multiplica(double a, double b) {
		
		double multiplicación = a * b;
		
		return multiplicación;
	}
	
}