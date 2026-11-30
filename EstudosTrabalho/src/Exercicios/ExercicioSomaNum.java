package Exercicios;

import java.util.Scanner;

public class ExercicioSomaNum {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		int n = scan.nextInt();
		
		int soma = 0;
		
		for (int i = 1; i <= n; i++) {
			soma += i;
			
		}
		
		System.out.println("Soma: " + soma);
		scan.close();
	}
}
