package colecoes;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Mapa {

	public static void main(String[] args) {
		
		Map<Integer, String> usuarios = new HashMap<Integer, String>();
		usuarios.put(1, "Felipe"); // 1° cenario adicionou
//		usuarios.put(1, "Felippe"); // 2° cenario alterou
		usuarios.put(2, "felippe");
		usuarios.put(3, "Bella");
		usuarios.put(4, "bela");
		
		System.out.println(usuarios.size());
		System.out.println(usuarios.isEmpty()); // Identifica se tem elemento
		
		System.out.println(usuarios.keySet());
		System.out.println(usuarios.values());
		System.out.println(usuarios.entrySet());
		
		System.out.println(usuarios.containsKey(20)); // Vai procurar a primeira chave
		System.out.println(usuarios.containsValue("Felipe"));
		
		System.out.println(usuarios.get(2)); // Vai retornar o 2° elemento
		System.out.println(usuarios.remove(1)); // remove pela chave
		System.out.println(usuarios.remove(1, "Carlos"));
		
		for(int chave: usuarios.keySet()) {
			System.out.println(chave); // Percorre dentro de USUARIOs e pega a chave
		}
		for(String valor: usuarios.values()) {
			System.out.println(valor); // Percorre dentro de USUARIOS e pega os elementos
		}
		for(Entry<Integer, String> registro: usuarios.entrySet()) {
			System.out.print(registro.getKey() + "->");
			System.out.println(registro.getValue());
		}
		
		
	}
}
