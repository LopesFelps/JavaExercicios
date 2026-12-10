package ClassesEMetodos;

public class DataTeste {

	public static void main(String[] args) {
		
		Data date1 = new Data(24, 01, 2006); // Passo os parametros na chamada do objeto
		
		
		var date2 = new Data();
		date2.dia = 24;
		date2.mes = 05;
		date2.ano = 2004;
		
		System.out.printf("Sua data de nascimento é: %d/%d/%d.\n", date1.dia, date1.mes,
				date1.ano);
		System.out.printf("Sua data de nascimento é: %d/%d/%d.", date2.dia, date2.mes,
				date2.ano);
	}
}
