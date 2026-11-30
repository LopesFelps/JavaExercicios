package Exercicios;

import java.util.Scanner;

public class ExercicioSenhaCorreta {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Digite a senha: ");
		String senha = scan.next();

		while (!senha.equalsIgnoreCase("felipe")) {
			System.out.println("Senha errada!");
			System.out.println("Digite a senha: ");
			senha = scan.next();

		}

		if (senha.equalsIgnoreCase("felipe")) {
			System.out.println("Acesso Permitido");
		}
		scan.close();
	}
}
