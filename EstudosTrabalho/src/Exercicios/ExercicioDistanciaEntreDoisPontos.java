package Exercicios;

import java.util.Scanner;

public class ExercicioDistanciaEntreDoisPontos {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		double x1 = entrada.nextDouble();
		double y1 = entrada.nextDouble();
		double x2 = entrada.nextDouble();
		double y2 = entrada.nextDouble();
		
		double parteX = (x2 - x1) * (x2 - x1);
		double parteY = (y2 - y1) * (y2 - y1);
		
		double distancia = Math.sqrt(parteX + parteY);
		
		System.out.printf("%.4f\n", distancia);
		
		entrada.close();
		
	}

}
