package Exercicios;

import java.util.Scanner;

public class ExerciciosConvCparaF {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite a temperatura em °C: ");
		int tempCelsius = scan.nextInt();
		
		int convFahrenheit = (tempCelsius * 9 / 5) + 32;
		
		System.out.printf("O resultado da conversão foi de %d°C para %d°F."
				, tempCelsius, convFahrenheit);
		
		scan.close();
	}
}
