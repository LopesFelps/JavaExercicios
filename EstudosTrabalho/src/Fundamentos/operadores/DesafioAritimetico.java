package Fundamentos.operadores;

public class DesafioAritimetico {
	public static void main(String[] args) {
		
		int a = 3 * 4 - 10;
		int b = (int)Math.pow(a, 3);
		double c = Math.pow(a, 3);
		
		System.out.println(b);
		System.out.println(c);
		
		
		double primeiraSentenca = Math.pow(6 * (3 + 2), 2) / (3.0 * 2);
		
		System.out.println(primeiraSentenca);
		
		int segundaSentenca = ((1 - 5) * (2 - 7)) / 2;
		double segundaPow = Math.pow(segundaSentenca, 2);
		
		System.out.println(segundaPow);
		
		double terceiraSetenca = primeiraSentenca - segundaPow;
		
		System.out.println(terceiraSetenca);
		
		double cinquentaElevado = Math.pow(terceiraSetenca, 3);
		double dezElevado = Math.pow(10, 3);
		
		double resultado = cinquentaElevado / dezElevado;
		System.out.println(resultado);
		
		
		
	}
}
