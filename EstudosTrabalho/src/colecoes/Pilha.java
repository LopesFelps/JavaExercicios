package colecoes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {

	public static void main(String[] args) {
		
		Deque<String> livros = new ArrayDeque<String>();
		
		livros.add("O pequeno Príncipe");
		livros.push("Don Quixote"); //Não retorna nada
		livros.push("O hobbit");
		
		for(String livro: livros) {
			System.out.println(livro);
		}
		
		System.out.println(livros.peek()); // Pega o primeiro elemento da pilha
		System.out.println(livros.element()); // Pega o primeiro elemento da pilha
		
		System.out.println(livros.pop());
		System.out.println(livros.poll());
		System.out.println(livros.poll());
		System.out.println(livros.poll());
//		System.out.println(livros.pop());
//		System.out.println(livros.remove());
		
//		livros.size();
//		livros.clear();
//		livros.contains();
//		livros.isEmpty();
		
		
		
	}
}
