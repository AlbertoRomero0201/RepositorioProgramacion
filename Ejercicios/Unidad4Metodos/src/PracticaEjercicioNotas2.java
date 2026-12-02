
public class PracticaEjercicioNotas2 {
	
	public static void main(String[] args) {
		
		//DEFINIMOS LOS VECTORES DE TIPO STRING
		
		String[] alumnos = {"José", "Miguel", "Juan", "Pedro", "María", "Irene", "Carmen", "Gracia"}, asignaturas = {"lengua", "inglés", "física", "música"};
		
		//DEFINIMOS EL ARRAY DE TIPO DOUBLE
		
		double notas[][] = new double[alumnos.length][asignaturas.length];
		
		//DEFINIMOS LOS STRING PARA ALMACENAR INFORMACIÓN MÁS ADELANTE
		
		String alumnoMediaBaja, asignaturaMediaBajo4;
		
		//Rellenamos el array de notas
		
		for (int i = 0; i < alumnos.length; i++) {
			for (int j = 0; j < asignaturas.length; j++) {
				notas[i][j] = 10 * Math.random();
			}
		}
		
		//IMPRIMIMOS LOS ALUMNOS Y SUS NOTAS MEDIAS
		
		double mediaAlumnos[] = mediaAlumno(alumnos, asignaturas, notas);
		
		System.out.println("NOTA MEDIA DE LOS ALUMNOS:");
		
		for (int i = 0; i < alumnos.length; i++) {
			System.out.printf(alumnos[i] + "\t %.2f%n", mediaAlumnos[i]);
		}
		
		System.out.println("\n");
		
		//IMPRIMIMOS LAS ASIGNATURAS Y SUS MEDIAS
		
		double mediaAsignatura[] = mediaAsignatura(alumnos, asignaturas, notas);
		
		System.out.print("NOTA MEDIA DE LAS ASIGNATURAS:\n");
		
		for (int i = 0; i < asignaturas.length; i++) {
			System.out.printf(asignaturas[i] + "\t %.2f%n", mediaAsignatura[i]);
		}

		System.out.println("\n");
		
		//IMPRIMIMOS AL ALUMNO CON LA NOTA MEDIA MAS BAJA
		
		alumnoMediaBaja = alumnoMediaBaja(mediaAlumnos, alumnos);
		System.out.print("ALUMNO CON LA NOTA MEDIA MÁS BAJA: " + alumnoMediaBaja);
		
		System.out.println("\n");
		
		//IMPRIMIMOS LA PRIMERA ASIGNATURA CON NOTA MEDIA POR DEBAJO DE 4
		
		asignaturaMediaBajo4 = mediaBajo4(mediaAsignatura, asignaturas);
		if(asignaturaMediaBajo4 == "") {
			System.out.println("NO HAY NINGUNA ASIGNATURA CON NOTA MEDIA BAJO 4");
		}else {
			System.out.println("LA PRIMERA ASIGNATURA CON LA NOTA MEDIA BAJO 4 ES: " + asignaturaMediaBajo4);
		}
		

	}

	
	
	
	public static double[] mediaAlumno(String[] alumnos, String[] asignaturas, double[][] notas) {
		double mediaAlumnos[] = new double[alumnos.length];
		double media = 0;
		
		for (int i = 0; i < alumnos.length; i++) {
			for (int j = 0; j < asignaturas.length; j++) {
				media += notas[i][j];
			}
			mediaAlumnos[i] = media/((double)alumnos.length);
			
			media = 0;
		}
		
		
		return mediaAlumnos;
	}
	
	
	
	
	public static double[] mediaAsignatura(String[] alumnos, String[] asignaturas, double[][] notas) {
		
		double mediaAsignatura[] = new double[asignaturas.length];
		
		double media = 0;
		
		for (int j = 0; j < asignaturas.length; j++) {
			for (int i = 0; i < alumnos.length; i++) {
				media += notas[i][j];
			}
			mediaAsignatura[j] = media/((double)alumnos.length);
			media = 0;
		}
		
		return mediaAsignatura;
	}
	
	
	
	
	
	public static String alumnoMediaBaja(double[]mediaAlumnos, String[]Alumnos) {
		String alumno = "";
		double mediaActual = 10;
		
		for (int i = 0; i < mediaAlumnos.length; i++) {
			if (mediaActual > mediaAlumnos[i]) {
				alumno = Alumnos[i];
			}
		}
		
		return alumno;
	}
	
	
	
	
	public static String mediaBajo4(double[] mediaAsignaturas, String[] asignaturas) {
		String asignatura = "";
		
		for (int i = 0; i < mediaAsignaturas.length; i++) {
			if (4 > mediaAsignaturas[i] && asignatura == "") {
				asignatura = asignaturas[i];
				}	
			
		}
		
		return asignatura;
	}
}
