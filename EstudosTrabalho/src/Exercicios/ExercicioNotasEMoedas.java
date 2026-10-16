package Exercicios;

import java.util.Scanner;

public class ExercicioNotasEMoedas {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int c = (int) Math.round(s.nextDouble() * 100);

		System.out.println("NOTAS:");
		int[] v = { 10000, 5000, 2000, 1000, 500, 200 };
		for (int i : v) {
			System.out.printf("%d nota(s) de R$ %.2f\n", c / i, i / 100.0);
			c %= i;
		}

		System.out.println("MOEDAS:");
		int[] m = { 100, 50, 25, 10, 5, 1 };
		for (int i : m) {
			System.out.printf("%d moeda(s) de R$ %.2f\n", c / i, i / 100.0);
			c %= i;
		s.close();
		}
	}
}
