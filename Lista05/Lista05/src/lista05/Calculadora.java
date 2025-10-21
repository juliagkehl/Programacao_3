package lista05;

/** Classe para representar uma calculadora simples 
 * Operações: somar, subtrair, multiplicar e dividir 
 * @author Julia 
 * */
public class Calculadora {
	
	/** Metodo para somar duas variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void somar (int a, int b) {
		int soma = a + b;
		System.out.println("Método chamado: somar (int, int)");
		System.out.println(a + " somado a " + b + " = " + soma);
}
	/** Metodo para somar tres variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void somar (int a, int b ,int c) {
		int soma = a + b + c;
		System.out.println("Método chamado: somar (int, int, int)");
		System.out.println(a + " somado a " + b + " e a " + c + " = " + soma);
}
	/** Metodo para somar duas variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void somar (double a, double b) {
		double soma = a + b;
		System.out.println("Método chamado: somar (double, double)");
		System.out.println(a + " somado a " + b + " = " + soma);
}
	/** Metodo para somar tres variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void somar (double a, double b ,double c) {
		double soma = a + b + c;
		System.out.println("Método chamado: somar (double, double, double)");
		System.out.println(a + " somado a " + b + " e a " + c + " = " + soma);
}
	/** Metodo para subtrair duas variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void subtrair (int a, int b) {
		int subtracao = a - b;
		System.out.println("Método chamado: subtrair (int, int)");
		System.out.println(a + " subtraido de " + b + " = " + subtracao);
}
	/** Metodo para subtrair tres variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void subtrair (int a, int b, int c) {
		int subtracao = a - b - c;
		System.out.println("Método chamado: subtrair (int, int, int)");
		System.out.println(a + " subtraido de " + b + " e de "+ " = " + subtracao);
}
	/** Metodo para subtrair duas variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void subtrair (double a, double b) {
		double subtracao = a - b;
		System.out.println("Método chamado: subtrair (double, double)");
		System.out.println(a + " subtraido de " + b + "e de "+ " = " + subtracao);
}
	/** Metodo para subtrair tres variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void subtrair (double a, double b, double c) {
		double subtracao = a - b - c;
		System.out.println("Método chamado: subtrair (double, double, double)");
		System.out.println(a + " subtraido de " + b + "e de "+ " = " + subtracao);
}
	/** Metodo para multiplicar duas variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void multiplicar(int a, int b) {
		int multiplicacao = a * b;	
		System.out.println("Método chamado: multiplicar (int, int)");
		System.out.println(a + " multiplicado por " + b + " = " + multiplicacao);
}
	/** Metodo para multiplicar tres variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void multiplicar (int a, int b, int c) {
		int multiplicacao = a * b * c;
		System.out.println("Método chamado: multiplicar (int, int, int)");
		System.out.println(a + " multiplicado por " + b + " e por " + c + " = " + multiplicacao);
		
}
	/** Metodo para multiplicar duas variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void multiplicar (double a, double b) {
		double multiplicacao = a * b;
		System.out.println("Método chamado: multiplicar (double, double)");
		System.out.println(a + " multiplicado por " + b + " = " + multiplicacao);

}
	/** Metodo para multiplicar tres variaveis do tipo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void multiplicar (double a, double b, double c) {
		double multiplicacao = a * b * c;
		System.out.println("Método chamado: multiplicar (double, double, double)");
		System.out.println(a + " multiplicado por " + b + " e por " + c + " = " + multiplicacao);
}
	/** Metodo para dividir duas variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void dividir (int a, int b) { 
		int divisao = a / b;
		if (b <= 0) {
			System.out.println("Não é possível dividir por 0! Tente outro número");
		} else {
			System.out.println("Método chamado: dividir (int, int)");
			System.out.println(a + " dividido por " + b + " = " + divisao);
		}
}
	/** Metodo para dividir tres variaveis inteiras
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void dividir (int a, int b, int c) { 
		int divisao = a / b / c;
		if (b == 0 || c == 0) {
			System.out.println("Não é possível dividir por 0! Tente outro número");
		} else {
			System.out.println("Método chamado: dividir (int, int, int)");
			System.out.println(a + " dividido por " + b + "e por " + c + " = " + divisao);
		}
}
	/** Metodo para dividir duas variaveis do tiplo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * */
	public void dividir (double a, double b) { 
		double divisao = a / b ;
		if (b == 0) {
			System.out.println("Não é possível dividir por 0! Tente outro número");
		} else {
			System.out.println("Método chamado: dividir (double, double)");
			System.out.println(a + " dividido por " + b + " = " + divisao);
		}
}
	/** Metodo para dividir duas variaveis do tiplo double
	 * @param a Valor 1
	 * @param b Valor 2
	 * @param c Valor 3
	 * */
	public void dividir (double a, double b, double c) { 
		double divisao = a / b / c  ;
		if (b == 0 || c == 0) {
			System.out.println("Não é possível dividir por 0! Tente outro número");
		} else {
			System.out.println("Método chamado: dividir (double, double, double)");
			System.out.println(a + " dividido por " + b + " = " + divisao);
		}
}

}
	





