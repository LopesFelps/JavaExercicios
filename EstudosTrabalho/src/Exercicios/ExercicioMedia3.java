package Exercicios;

import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ExercicioMedia3 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		double n1 = scan.nextDouble();
		double n2 = scan.nextDouble();
		double n3 = scan.nextDouble();
		double n4 = scan.nextDouble();

		double media = (n1 * 2 + n2 * 3 + n3 * 4 + n4) / 10.0;

		BigDecimal mediaFormatada = BigDecimal.valueOf(media).setScale(1, RoundingMode.HALF_EVEN);

		System.out.println("Media: " + mediaFormatada);

		if (media >= 7.0) {
			System.out.println("Aluno aprovado.");

		} else if (media < 5.0) {
			System.out.println("Aluno reprovado.");

		} else {
			System.out.println("Aluno em exame.");

			double notaExame = scan.nextDouble();

			System.out.printf("Nota do exame: %.1f%n", notaExame);

			double mediaFinal = (media + notaExame) / 2.0;

			if (mediaFinal >= 5.0) {
				System.out.println("Aluno aprovado.");
			} else {
				System.out.println("Aluno reprovado.");
			}

			System.out.printf("Media final: %.1f%n", mediaFinal);
		}

		scan.close();
	}
}
