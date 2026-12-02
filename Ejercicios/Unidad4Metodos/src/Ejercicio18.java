import java.util.*;

public class Ejercicio18 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce tu DNI sin tu letra, te dire la letra que le corresponde:");
		int DNI = scanner.nextInt();
		
		System.out.println("La letra de tu DNI es " + LetraDNI(DNI));
		
		scanner.close();
	}
	
	
	
	
	public static char LetraDNI(int a) {
		char letra = ' ';
		
		char[] letrasDNI = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};
		
		letra = letrasDNI[a % 23];
		
		return letra;
	}

}
