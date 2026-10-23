package Fundamentos;

import java.util.Scanner;

public class DesafioCalculadora {
	public static void main(String[] args) {
		// Ler num1 
		// Ler num2
		// + - * ? %
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite o primeiro número: ");
		double num1 = scan.nextDouble();
		
		System.out.println("\nDigite o segundo número: ");
		double num2 = scan.nextDouble();
		
		System.out.println("\nDigite o operador do cálculo (+ ; - ; * ; / ; %): ");
		String operador = scan.next();
		
		// lógica
		
		double resultado = "+".equals(operador) ? num1 + num2 : 0;
		resultado = "-".equals(operador) ? num1 - num2 : resultado;
		resultado = "*".equals(operador) ? num1 * num2 : resultado;
		resultado = "/".equals(operador) ? num1 / num2 : resultado;
		resultado = "%".equals(operador) ? num1 % num2 : resultado;
		
		
		System.out.printf("%.2f %s %.2f = %.2f", num1, operador, num2, resultado);
		
		scan.close();
	}
}
