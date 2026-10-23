package Exercicios;

import java.util.Scanner;

public class ExercicioIMC {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite seu peso em KG: ");
		double peso = scan.nextDouble();
		
		System.out.println("Digite sua altura em METROS: ");
		double altura = scan.nextDouble();
		
		double calculoImc = peso / Math.pow(altura, 2);		
		String classificacao = calculoImc < 18.5 ? "Abaixo do peso"
				: calculoImc < 24.9 ? "Peso normal"
				: calculoImc < 29.9 ? "Sobrepeso"
				: calculoImc < 34.9 ? "Obesidade"
				: calculoImc < 39.9 ? "Obesidade grau II"
				: calculoImc >= 40.0 ? "Obesidade Grau III" : "Inválido";
				
		System.out.println(classificacao);
		scan.close();
	}
}
