package Fundamentos.EstruturasDeControle.Desafios;

import java.util.Scanner;

public class DesafioUm {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Informe um numero de 0 a 10: ");
		int numero = scan.nextInt();

		if (numero > 0 && numero < 10) {
			if (numero % 2 == 0) {
				System.out.printf("%d é par", numero);
			} else {
				System.out.printf("%d não é par", numero);
			}
		} else {
			System.out.println("Numero não está entre 0 e 10");
		}
		
		scan.close();
	}
}
