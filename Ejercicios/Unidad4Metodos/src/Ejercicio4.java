import java.util.*;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introduce un número entero, te dire si es negativo, positivo o cero: ");
		int num = scanner.nextInt();
		
		int resultado = dimeSigno(num);
		
		switch (resultado){
			case -1:
				System.out.println("es negativo");
				break;
			case 1:
				System.out.println("es positivo");
				break;
			case 0:
				System.out.println("es un 0");
				break;
			
		}
		
		scanner.close();
	}
	
	
	
	
	
	public static int dimeSigno(int a) {
		int signo;
		
		if(a > 0) {
			signo = 1;
		}else if(a < 0) {
			signo = -1;
		}else {
			signo = 0;
		}
		
		return signo;
	}

}
