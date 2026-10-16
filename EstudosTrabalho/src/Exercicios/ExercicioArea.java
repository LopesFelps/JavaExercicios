package Exercicios;

import java.util.Scanner;

public class ExercicioArea {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		double a = entrada.nextDouble();
		double b = entrada.nextDouble();
		double c = entrada.nextDouble();
		
		double calculoA = (a * c) / 2;
		double calculoB = 3.14159 * c * c;
		double calculoC = ((a + b) * c) / 2;
		double calculoD = b * b;
		double calculoE = a * b;
		
		System.out.printf("TRIANGULO: %.3f\n", calculoA);
		System.out.printf("CIRCULO: %.3f\n", calculoB);
		System.out.printf("TRAPEZIO: %.3f\n", calculoC);
		System.out.printf("QUADRADO: %.3f\n", calculoD);
		System.out.printf("RETANGULO: %.3f\n", calculoE);
		
		entrada.close();
		
	}
}