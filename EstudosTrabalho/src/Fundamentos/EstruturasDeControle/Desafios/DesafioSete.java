package Fundamentos.EstruturasDeControle.Desafios;

import java.util.Scanner;

public class DesafioSete {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner (System.in);
		
		int somadorDeNumeros = 0;
		int numero = 0;
		
		while (numero >= 0) {
			System.out.println("Digite um numero inteiro (Ou negativo para sair): ");
			numero = scan.nextInt();
			if (numero >= 0) {
				somadorDeNumeros += numero;
				System.out.printf("\nSoma do numero até o momento: %d\n", somadorDeNumeros);
			}
		}
		
		System.out.println("Você saiu do contador");
		scan.close();
	}
}
