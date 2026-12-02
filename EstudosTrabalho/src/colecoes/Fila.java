package colecoes;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {

	public static void main(String[] args) {
		
		Queue<String> fila = new LinkedList<String>();
		
		// Offer e Add -> Adicionam elementos na fila
		// Diferença é o comportamento quando a fila está cheia
		fila.add("Felipe"); // Retorna falso
		fila.offer("Bella"); // Lança uma exceção 
		fila.add("Lucas");
		fila.offer("Raquel");
		fila.add("Evandro");
		fila.offer("Rafael");
		
		// Peek e element -> obter o proximo elementos da fila (sem remover)
		// Diferença é o comportamento ocorre quando a fila está vazia

		System.out.println(fila.peek()); // Retorna null
		System.out.println(fila.peek()); 
		System.out.println(fila.element()); // Lança uma exceção
		System.out.println(fila.element());
		

		
		// Poll e Remove -> obter o proximo elemento da fila e remove
		
		// Difereça é o comportamento ocorre quando a fila está vazia
		
		System.out.println(fila.poll()); // Retorna null
		System.out.println(fila.remove()); // Lança uma exceção
		System.out.println(fila.poll());
		System.out.println(fila.poll());
		System.out.println(fila.poll());
		System.out.println(fila.poll());
		System.out.println(fila.poll());
		
		
//		fila.size();
//		fila.clear();
//		fila.isEmpty();
//		fila.contains();
	}
}
