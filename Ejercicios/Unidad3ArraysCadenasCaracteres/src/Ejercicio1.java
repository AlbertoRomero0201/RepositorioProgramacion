import java.util.*;

public class Ejercicio1 {

	public static void main(String[] args) {
		
	Scanner scanner = new Scanner(System.in);
	
	final int NUM_ALUMNOS = 10;
	final int NUM_ASIGNATURAS = 6;
	
	String[] nombreAlumnos = {"Pepe", "Pedro", "Pablo", "Noelia", "Marta", "Lorena", "Ramon", "Oscar", "Nicole", "Raul"};
	String[] Asignaturas = {"Mates", "Lengua", "Ciencia", "Fisica", "Ingles", "Biologia"};
	
	int notas[][] = new int[NUM_ALUMNOS][NUM_ASIGNATURAS];
	
	for (int alumno = 0; alumno < notas[alumno].length; alumno++) {
		for (int asignatura = 0; asignatura < NUM_ASIGNATURAS; asignatura++) {
			notas[alumno][asignatura] = (int)(Math.random()*10);
		}
	}
	
	System.out.println("\t");
	
	for (int materia=0; materia <Asignaturas.length; materia++) {
		System.out.print("\t"+ Asignaturas[materia]);
	}
		
	System.out.println();
	
	for (int alumno=0; alumno < NUM_ALUMNOS; alumno++) {
		System.out.print(nombreAlumnos[alumno] + "\t");
		for (int materia = 0; materia < NUM_ASIGNATURAS; materia++) {
			System.out.print(notas[alumno][materia] + "\t");
		}
		System.out.println();
	}
	
	scanner.close();
	
	}
	
	
	
	
}
