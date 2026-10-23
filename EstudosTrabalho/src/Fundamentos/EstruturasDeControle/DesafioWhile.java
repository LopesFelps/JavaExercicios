package Fundamentos.EstruturasDeControle;

import java.util.Scanner;

public class DesafioWhile {
	public static void main(String[] args) {
		// Calcular media de notas de uma turma (nao sei x alunos)
		// user digitar nota válida de 0 a 10
		// quando user digitar nota válida, armazenar esse valor da nota em uma
		// variavel "total", e sempre que uma nova nota for digitada
		// acrescentar na variavel "total", de tal forma que armazene todas as notas
		// e usar outra variavel, pra definir quantas notas válidas foram digitadas
		// tenha o: total; qtd notas; media
		// para sair, quando user digitar -1
		
		Scanner scan = new Scanner(System.in);
		
		int qtdNotas = 0;
		double nota = 0;
		double total = 0;
		
		while (nota != -1) {
			System.out.println("Informa a nota (ou -1 p/sair): ");
			nota = scan.nextDouble();
			
			if (nota >=0 && nota <=10) {
				total += nota;
				qtdNotas++;				
			} else if (nota != -1) {
				System.out.println("Nota inválida!\nDigite uma nota válida");
			}
		}
		
		double media = total / qtdNotas; 
		System.out.printf("Média = %.2f", media);
		
		scan.close();
	}
}
