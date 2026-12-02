
public class OperacionesMatematicas {

	public static void main(String[] args) {
		
		int resultado = Suma(10, 15, 5);
		
		System.out.println(resultado);

	}

	

	public static int Suma(int x, int y) {
	
		int resultado;
	
		resultado = x + y;
	
		return resultado;
	
	}

	
	
	public static int Suma(int x, int y, int z) {
		
		int resultado;
	
		resultado = Suma(x, y) + z;
	
		return resultado;
	
	}
	
}