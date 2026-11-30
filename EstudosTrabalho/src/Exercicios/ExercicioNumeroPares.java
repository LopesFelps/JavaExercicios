package Exercicios;

public class ExercicioNumeroPares {

	public static void main(String[] args) {
		
		for (int i = 1; i < 30; i++) {
			if (i % 2 == 0) {
				System.out.printf("Numero %d é par\n", i);
			}
		}
	}
}
