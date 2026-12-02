import java.util.*;



public class Ejercicio21 {

	public static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		
		
		int elegido;
		double circunferencia, area, volumen, radio;
		
		do {
		elegido = menu();
		
		if(elegido == 1) {
			circunferencia = circunferencia(pideRadio());
			System.out.printf("La circunferencia es: %.2f%n", circunferencia);
		}else if(elegido == 2) {
			area = area(pideRadio());
			System.out.printf("El area es: %.2f%n", area);
		}else if(elegido == 3) {
			volumen = volumen(pideRadio());
			System.out.printf("El volumen es: %.2f%n", volumen);
		}else if(elegido == 4){
			radio = pideRadio();
			circunferencia = circunferencia(radio);
			area = area(radio);
			volumen = volumen(radio);
			System.out.printf("La circunferencia es: %.2f, el area es: %.2f y el volumen es: %.2f%n", circunferencia, area, volumen);
		}
		}while(elegido != 5);
		
		
		scanner.close();
	}
	
	
	
	
	
	public static int menu() {
		
		int menuElegido;
		String menu = "";
		do {
		System.out.println("bienvenido al menu de la calculadora de Circunferencia, Radio y Volumen de una esfera! Por favor, escoja una operación (Circunferencia/Area/Volumen/Todos/Salir)");
		menu = scanner.nextLine();
		}
		while(!menu.equalsIgnoreCase("circunferencia") && !menu.equalsIgnoreCase("area") && !menu.equalsIgnoreCase("volumen") && !menu.equalsIgnoreCase("todos") && !menu.equalsIgnoreCase("salir"));
		
		if(menu.equalsIgnoreCase("circunferencia")) {
			menuElegido = 1;
		}else if (menu.equalsIgnoreCase("area")){
			menuElegido = 2;
		}else if (menu.equalsIgnoreCase("volumen")){
			menuElegido = 3;
		}else if (menu.equalsIgnoreCase("todos")){
			menuElegido = 4;
		}else {
			menuElegido = 5;
		}
		
		return menuElegido;
	}
	
	
	
	
	
	public static double pideRadio() {
		
		double radio;
		
		System.out.print("Introduce el radio: ");
		radio = scanner.nextDouble();
		scanner.nextLine();
		
		return radio;
	}
	
	
	
	
	
	public static double circunferencia(double r) {
		double circunferencia;
		
		circunferencia = Math.PI * r * 2;
		
		return circunferencia;
	}
	
	
	
	
	
	public static double area(double r) {
		double area;
		
		area = Math.PI * Math.pow(r, 2);
		
		return area;
	}
	
	
	
	
	public static double volumen(double r) {
		double volumen;
		
		volumen = (4.0/3.0) * Math.PI * Math.pow(r, 3);
		
		return volumen;
	}
	
	

}
