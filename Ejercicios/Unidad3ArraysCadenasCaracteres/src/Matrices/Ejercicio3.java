package Matrices;

import java.util.*;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		int NumerosPositivos = 0;
		int NumerosNegativos = 0;
		int Ceros = 0;
		
		//Creación de la matriz
		
		System.out.print("Por favor, intruzca el numero de columnas: ");
		int M = scanner.nextInt();
		System.out.print("Por favor, introduzca el numero de filas: ");
		int N = scanner.nextInt();
		
		int tabla[][] = new int[M][N];
		
		//Introducción de valores
		
		System.out.print("introduzca " + M*N + " valores numéricos: ");
		
		for (int i = 0; i < M; i++) {
			for (int j = 0; j < N; j++) {
				tabla[i][j] = scanner.nextInt();
				
				//Analisis del numero
				
				if(tabla[i][j] < 0) {
					NumerosNegativos++;
				}else if(tabla[i][j] > 0) {
					NumerosPositivos++;
				}else {
					Ceros++;
				}
			}
		}
		
		System.out.println("Has introducido " + NumerosPositivos + " numeros positivos, " + NumerosNegativos + " numeros negativos y " + Ceros + " ceros.");
		
		scanner.close();
	}

}
