package lista05;

public class Main {

	public static void main(String[] args) {
		
	/*Funcionario f = new Funcionario("Fulano", 1000);
	Funcionario g = new Funcionario("Ciclano", 1500);
	Funcionario v = new Funcionario("Beltrano", 1200);
		
	Funcionario [] funcionario = {f, g, v};
		
	for (Funcionario fgv : funcionario) {
		fgv.dadosRH();
}
		
*/
		/*Calculadora calc = new Calculadora();
	calc.somar(10, 10);
	System.out.println();
	calc.somar(10, 10, 10);
	System.out.println();
	calc.somar(10.5, 10.5);
	System.out.println();
	calc.somar(10.5, 10.5, 10.5);
	System.out.println();
	
	calc.subtrair(10, 10);
	System.out.println();
	calc.subtrair(10, 10, 10);
	System.out.println();
	calc.subtrair(10.5, 10.5);
	System.out.println();
	calc.subtrair(10.5, 10.5, 10.5);
	System.out.println();
	
	calc.multiplicar(10, 10);
	System.out.println();
	calc.multiplicar(10, 10, 10);
	System.out.println();
	calc.multiplicar(2.5, 2.5);
	System.out.println();
	calc.multiplicar(2.5, 2.5, 2.5);
	System.out.println();
	
	calc.dividir(10, 10);
	System.out.println();
	calc.dividir(10, 5, 2);
	System.out.println();
	calc.dividir(5.5, 5.5);
	System.out.println();
	calc.dividir(10.0, 5.0, 2.0);
	System.out.println();
	
	 CalculadoraCientifica calccientifica = new CalculadoraCientifica();
	
	calccientifica.potencia(5, 2);
	calccientifica.raizQuadrada(9);
	calccientifica.exibirInformacoes();
*/
	FormaGeometrica fg = new FormaGeometrica();
	Retangulo r = new Retangulo(5.0, 3.0);
	Circulo c = new Circulo(10);
	Triangulo t = new Triangulo (5.0, 3.0, 2.0, 5.0, 3.0);
	
	FormaGeometrica [] formageometrica = {fg, r, c, t};
	
	for (FormaGeometrica forma : formageometrica) {
		forma.dados();
		System.out.println();
	}
	
	}

}
