package Exercicios;

import java.util.Scanner;

public class ExercicioOMaior {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int a = entrada.nextInt();
		int b = entrada.nextInt();
		int c = entrada.nextInt();
				
        int maior = a;        
        
        if (b > maior) {
            maior = b;
        }        
       
        if (c > maior) {
            maior = c;
        }
        
        System.out.println(maior + " eh o maior");
        
        entrada.close();		
	}
}
