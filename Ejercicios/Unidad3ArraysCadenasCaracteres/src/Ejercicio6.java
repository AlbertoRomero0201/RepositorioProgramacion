import java.util.*;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		final int numeroValores = 20;
		double sumaValores = 0;
		
		Scanner scanner = new Scanner(System.in);
		
		double[] arrayNumeros = new double[numeroValores];
		
		System.out.println("introduzca 20 numeros reales: ");
		
		for (int i = 0; i < numeroValores; i++) {
			arrayNumeros[i] = scanner.nextInt();
		}
		
		for (int i = 0; i<numeroValores; i++) {
			sumaValores += arrayNumeros[i];
		}
		
		double media;
		
		media = (sumaValores/numeroValores);

		System.out.println("la media de todos los numeros introducidos es: " + media);
		
		scanner.close();
	}

}
