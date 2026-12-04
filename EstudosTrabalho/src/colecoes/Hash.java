package colecoes;

import java.util.HashSet;

public class Hash {

	public static void main(String[] args) {
		
		HashSet<Usuario> usuarios = new HashSet<Usuario>();
		
		usuarios.add(new Usuario ("Felipe"));
		usuarios.add(new Usuario ("Bela"));
		usuarios.add(new Usuario ("Felipee"));
		
		boolean resultado = usuarios.contains(new Usuario("Felipe"));
		System.out.println(resultado);
		
		
		
	}
}
