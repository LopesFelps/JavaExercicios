package Exercicios;

import java.util.Scanner;

public class ExercicioConversaoFparaC {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite a temperatura em F°: ");
		int tempFahrenheit = scan.nextInt();
		
		int calcConversao = (tempFahrenheit - 32) * 5 / 9;
		
		System.out.printf("O resultado da conversão foi de %d°F para %d°C."
				, tempFahrenheit, calcConversao);
		scan.close();
		
	}
}
