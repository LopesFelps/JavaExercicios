package Fundamentos.operadores;

public class Ternario {
	public static void main(String[] args) {
		
		double media = 6.6;
		String resultadoParcial = media >= 5.0 ? "em recuperação" : "Reprovado";
		String resultadoFinal = media >= 7.0 ? "Aprovado" : resultadoParcial;
		
		System.out.println("O aluno está: " + resultadoFinal);
		
		double nota = 8.3;
		boolean bomComportamento = true;
		boolean passouPorMedia = nota >= 7;
		boolean temDesconto = bomComportamento && passouPorMedia;
		String resultado = temDesconto ? "sim" : "não";
		
		System.out.printf("Tem desconto? %s", resultado);
		
	}

}
