import java.util.*;

public class EjercicioIndicaMesDias {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int mes;
		
		System.out.print("Introduce un mes del año en valor numérico (1-12): ");
		mes = scanner.nextInt();
		
		IndicaMesDia(mes);
		
		scanner.close();
	}

	
	
	
	
	public static void IndicaMesDia(int a) {
		if(a>=1 && a<=12) {
			switch (a) {
			case 1:
				System.out.println("Enero, este mes tiene 31 días");
				break;
			case 2:
				System.out.println("Febrero, este mes tiene 28 días, 29 en años bisiestos");
				break;
			case 3:
				System.out.println("Marzo, este mes tiene 31 días");
				break;
			case 4:
				System.out.println("Abril, este mes tiene 30 días");
				break;
			case 5:
				System.out.println("Mayo, este mes tiene 31 días");
				break;
			case 6:
				System.out.println("Junio, este mes tiene 30 días");
				break;
			case 7:
				System.out.println("Julio, este mes tiene 31 días");
				break;
			case 8:
				System.out.println("Agosto, este mes tiene 31 días");
				break;
			case 9:
				System.out.println("Septiembre, este mes tiene 30 días");
				break;
			case 10:
				System.out.println("Octubre, este mes tiene 31 días");
				break;
			case 11:
				System.out.println("Noviembre, este mes tiene 30 días");
				break;
			case 12:
				System.out.println("Diciembre, este mes tiene 31 días");
				break;
			}
		}else {
			System.out.println("el valor es incorrecto");
		}
	}
}
