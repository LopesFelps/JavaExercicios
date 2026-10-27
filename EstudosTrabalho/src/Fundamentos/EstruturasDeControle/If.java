package Fundamentos.EstruturasDeControle;

import java.util.Scanner;

public class If {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Informa a média: ");
		double media = scan.nextDouble();

		if (media <= 10 && media >= 7.0) {
			System.out.println("Aprovado");
			System.out.println("Parabéns");
		}

		if (media < 7 && media >= 4.5) {
			System.out.println("Recuperação");
		}
		
		boolean criterioReprovacao = media >= 0 && media < 4.5;
		
		if (criterioReprovacao) {
			System.out.println("Reprovado");
		}
		scan.close();
	}
}
