package Exercicios;

import java.util.Scanner;

public class ExercicioLanche {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int codigoItem = scan.nextInt();
		int qtdItem = scan.nextInt();
		
		if (codigoItem == 1) {
			double cachorroQuente = 4.00;
			double valor = cachorroQuente * qtdItem;
			System.out.printf("Total: R$ %.2f\n", valor);
		} else if (codigoItem == 2) {
			double xSalada = 4.50;
			double valor = xSalada * qtdItem;
			System.out.printf("Total: R$ %.2f\n", valor);
		} else if (codigoItem == 3) {
			double xBacon = 5.00;
			double valor = xBacon * qtdItem;
			System.out.printf("Total: R$ %.2f\n", valor);
		} else if (codigoItem == 4) {
			double torradaSimples = 2.0;
			double valor = torradaSimples * qtdItem;
			System.out.printf("Total: R$ %.2f\n", valor);
		} else if (codigoItem == 5) {
			double refri = 1.50;
			double valor = refri * qtdItem;
			System.out.printf("Total: R$ %.2f\n", valor);
		}
		
		scan.close();
	}
}
