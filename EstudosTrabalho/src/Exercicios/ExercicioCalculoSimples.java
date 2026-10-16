package Exercicios;

import java.util.Scanner;

public class ExercicioCalculoSimples {
	
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int codigoPeca1 = entrada.nextInt();
		int quantidadePeca1 = entrada.nextInt();
		double valorUnitario1 = entrada.nextDouble();
		
		int codigoPeca2 = entrada.nextInt();
		int quantidadePeca2 = entrada.nextInt();
		double valorUnitario2 = entrada.nextDouble();
		
		double calculo = (quantidadePeca1 * valorUnitario1) + (quantidadePeca2 * valorUnitario2);
		
		System.out.printf("VALOR A PAGAR: R$ %.2f\n", calculo);
		
		entrada.close();
		
		
	}
	
}
