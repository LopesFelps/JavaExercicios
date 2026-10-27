package Fundamentos.EstruturasDeControle.Desafios;

import java.util.Scanner;

public class DesafioQuatro {

	public static void main(String[] args) {
		
		int contadorDeDivisores = 0;
		Scanner scan = new Scanner (System.in);
		
		System.out.println("Digite um numero para verificar se é primo: ");
		int numero = scan.nextInt();
		
		for (int i = 2; i < numero; i++) {
			if (numero % i == 0) {
				contadorDeDivisores++;
			}
		}
		
		if (contadorDeDivisores == 0) {
			System.out.println("\nO numero " + numero + " é primo.");
		} else {
			System.out.println("\nO numero " + numero + "não é primo.");
		}
		
		
		scan.close();
	}
}
