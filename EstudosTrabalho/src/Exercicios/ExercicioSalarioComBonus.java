package Exercicios;

import java.util.Scanner;

public class ExercicioSalarioComBonus {
	public static void main(String[] args) {
	
		Scanner entrada = new Scanner(System.in);
		
		String nome = entrada.nextLine();
		
		double salarioFixo = entrada.nextDouble();
		
		double totalVendasMes = entrada.nextDouble();
		
		double calculo = (totalVendasMes * 0.15) + salarioFixo;
		
		entrada.nextLine();
		
		System.out.printf("TOTAL = R$ %.2f\n", calculo);
		
		entrada.close();
		
	}

}
