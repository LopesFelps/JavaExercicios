package Exercicios;

import java.util.Scanner;

public class ExercicioTabuada {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um numero de 1 a 10: ");
		int num = scan.nextInt();
		
		for (int i = 1; i <= 10; i++) {
			int tabuada = num * i;
			System.out.printf("%d x %d = %d\n", num, i, tabuada);
		}
		scan.close();
	}
}
