import java.util.*;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int N, M;
		
		System.out.println("introduzca un valor para N (tamaño) : ");
		N = scanner.nextInt();
		System.out.println("introduzca un valor para M (contenido) : ");
		M = scanner.nextInt();
	
		int[] Array = new int[N];
	
		for (int i = 0; i<N; i++) {
				Array[i] = M;
				System.out.print(Array[i]);
		}
		
		scanner.close();

	}
}
