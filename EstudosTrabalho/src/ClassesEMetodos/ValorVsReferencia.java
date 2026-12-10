package ClassesEMetodos;

public class ValorVsReferencia {

	public static void main(String[] args) {

		double a = 2;
		double b = a; // atribuição por valor (Tipo primitivo)

		a++;
		b--;

		System.out.println(a + " " + b);

		Data d1 = new Data(1, 6, 2022);
		Data d2 = d1; // Atribuição por referencia (objeto)

		d1.dia = 31;
		d2.mes = 12;

		System.out.printf("%d/%d/%d\n", d1.dia, d1.mes, d1.ano);

		voltarDataParaValorPadrao(d1);

		System.out.printf("%d/%d/%d", d1.dia, d1.mes, d1.ano);
		
		int c = 5;
		alterarPrimitivo(c);
		System.out.println("\n" + c);

	}

	static void voltarDataParaValorPadrao(Data d) { // metodo
		d.dia = 1;
		d.mes = 1;
		d.ano = 1970;
	}

	static void alterarPrimitivo(int a) {
		a++;
	}
}
