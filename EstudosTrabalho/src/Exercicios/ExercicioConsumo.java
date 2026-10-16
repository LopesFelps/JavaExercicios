package Exercicios;

import java.util.Scanner;

public class ExercicioConsumo {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		int distanciaTotalPercorrida = entrada.nextInt();
		double totalCombustivel = entrada.nextDouble();
		
		double calculoConsumo = distanciaTotalPercorrida / totalCombustivel;
		
		System.out.printf("%.3f km/l\n", calculoConsumo);
		
		entrada.close();
	}

}
