import java.util.*;

public class EjercicioAuditoriaEmpresa {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int SalarioJefe, SalarioOficinistas, SalarioEncargado, numeroOficinistas, presupestoEmpresa;
		boolean proyectosTerminados;
		
		System.out.println("introduce el salario del jefe: ");
		SalarioJefe = scanner.nextInt();
		System.out.println("introduce el salario del encargado: ");
		SalarioEncargado = scanner.nextInt();
		System.out.println("introduce el salario de los oficinistas: ");
		SalarioOficinistas = scanner.nextInt();
		System.out.println("introduce el numero de oficinistas: ");
		numeroOficinistas = scanner.nextInt();
		System.out.println("introduce el presupuesto de la empresa: ");
		presupestoEmpresa = scanner.nextInt();
		System.out.println("Estan acabados los proyectos? (true/false) : ");
		proyectosTerminados = scanner.nextBoolean();
		
		AuditoriaEmpresa(SalarioJefe, SalarioEncargado, SalarioOficinistas, numeroOficinistas, presupestoEmpresa, proyectosTerminados);
		
		scanner.close();
	}
	
	
	
	
	
	public static Boolean AuditoriaEmpresa(int SalarioJefe, int SalarioEncargado, int SalarioOficinistas, int numeroOficinistas, int presupuestoEmpresa, Boolean proyectosTerminados) {
		Boolean retorno;
		int sumaSalario;
		
		if(!proyectosTerminados) {
			retorno = false;
			System.out.println("No se ha pasado la auditoría ya que no se ha completado el proyecto");
		}else {
			sumaSalario = SalarioEncargado + SalarioJefe + SalarioOficinistas*numeroOficinistas;
			if (sumaSalario > 20000) {
				retorno = false;
				System.out.println("No se ha pasado la auditoría ya que el gasto en personal es de " + sumaSalario + " y excede el límite mensual de 20000€");
			}else {
				if(presupuestoEmpresa > 100000) {
					retorno = false;
					System.out.println("No se ha pasado la auditoría ya que el presupuesto asignado de " + presupuestoEmpresa + "€ excede el límite establecido de 100000€");
				}else {
					retorno = true;
					System.out.println("¡Enhorabuena! ¡Ha pasado la auditoría! ¡Nos vemos el año que viene!");
				}
			}
			
		}
		
		return retorno;
	}
}
