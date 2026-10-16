package Exercicios;

import java.util.Scanner;

public class ExercicioConversãoTempo {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int tempoDuracao = entrada.nextInt();
		
		int horas = tempoDuracao / 3600;
		
		int minutos = (tempoDuracao % 3600) / 60;
		
		int segundos = tempoDuracao % 60;
		
		System.out.println(horas + ":" + minutos + ":" + segundos);
		
		entrada.close();
	}

}