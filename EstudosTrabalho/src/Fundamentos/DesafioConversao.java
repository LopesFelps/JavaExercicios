package Fundamentos;

import java.util.Scanner;

public class DesafioConversao {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Digite seu primeiro salário: ");
		String salario1 = scan.nextLine();

		System.out.print("Digite seu segundo salário: ");
		String salario2 = scan.nextLine();

		System.out.print("Digite seu terceiro salário: ");
		String salario3 = scan.nextLine();
		
		double salarioConv1 = Double.parseDouble(salario1.replace(",", "."));
		double salarioConv2 = Double.parseDouble(salario2.replace(",", "."));
		double salarioConv3 = Double.parseDouble(salario3.replace(",", "."));
		
		double media = (salarioConv1 + salarioConv2 + salarioConv3) / 3;
		
		System.out.printf("A média do sálario é: R$ %.2f ", media);
		
		scan.close();
	}
}
