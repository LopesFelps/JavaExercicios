package Exercicios;
import java.util.Scanner;

public class ExercicioDistancia {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
      
        int distancia = entrada.nextInt();
       
        int tempo = distancia * 2;
        
        System.out.println(tempo + " minutos");
        
        entrada.close();
    }
}