package Fundamentos.EstruturasDeControle;

import java.util.Scanner;

public class DesafioDiaSemana {
	public static void main(String[] args) {
		// Domingo -> 1
		// Quarta -> 4
		// Terça -> 3
		Scanner scan = new Scanner (System.in);
		
		System.out.println("Digite um dia da semana: ");
		String diaSemana = scan.next();
		
		if (diaSemana.equalsIgnoreCase("Domingo")) {
			int diaNumero = 1;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Segunda")) {
			int diaNumero = 2;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Terca")) {
			int diaNumero = 3;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Quarta")) {
			int diaNumero = 4;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Quinta")) {
			int diaNumero = 5;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Sexta")) {
			int diaNumero = 6;
			System.out.println(diaNumero);
		} else if (diaSemana.equalsIgnoreCase("Sabado")) {
			int diaNumero = 7;
			System.out.println(diaNumero);
		} else {
			System.out.println("Dia inválido");
		}
		scan.close();
		
	}
}
