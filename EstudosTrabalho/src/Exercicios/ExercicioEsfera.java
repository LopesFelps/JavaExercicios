package Exercicios;

import java.util.Scanner;

public class ExercicioEsfera {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		double pi = 3.14159;

		double raio = entrada.nextDouble();

		double calculoVolume = (4 / 3.0) * pi * raio * raio * raio;
		
		System.out.printf("VOLUME = %.3f\n", calculoVolume);
		
		entrada.close();

	}

}
