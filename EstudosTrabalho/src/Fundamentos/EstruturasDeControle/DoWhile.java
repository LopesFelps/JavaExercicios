package Fundamentos.EstruturasDeControle;

import java.util.Scanner;

public class DoWhile {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String texto = "";

		do {
			System.out.println("Voce precisa falar as palavras mágicas...");
			System.out.print("Quer sair? ");
			texto = scan.nextLine();
		} while (!texto.equals("por favor"));

		System.out.println("obrigado!");
		scan.close();
	}
}
