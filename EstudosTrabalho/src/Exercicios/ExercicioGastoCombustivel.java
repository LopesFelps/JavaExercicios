package Exercicios;

import java.util.Scanner;

public class ExercicioGastoCombustivel {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		byte gastoViagem = entrada.nextByte();
		byte velocidadeMedia = entrada.nextByte();
		
		double calculo = (gastoViagem * velocidadeMedia) / 12.0;
		
		System.out.printf("%.3f\n", calculo);
		
		entrada.close();
	}
}
