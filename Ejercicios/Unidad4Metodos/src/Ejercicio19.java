import java.util.*;

public class Ejercicio19 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Introduce tres numeros y te dire si cumplen el teorema de pitagoras: ");
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		int c = scanner.nextInt();
		
		System.out.println(ComprobarPitagoras(a, b, c));
		
		scanner.close();
	}
	

	
	
	
	public static boolean ComprobarPitagoras(int a, int b, int c) {
		boolean cumplePitagoras = false;
		
		if ((Math.pow(a, 2) + Math.pow(b, 2) ) == Math.pow(c, 2)) {
			cumplePitagoras = true;
		} else if ((Math.pow(b, 2) + Math.pow(c, 2) ) == Math.pow(a, 2)) {
			cumplePitagoras = true;
		} else if ((Math.pow(a, 2) + Math.pow(c, 2) ) == Math.pow(b, 2)) {
			cumplePitagoras = true;
		}
		
		return cumplePitagoras;
	}
}
