package lista05;

/** Classe para representar uma calculadora científica
 * Classe herdada da classe principal Calculadora
 * Operações: potencia e raiz quadrada
 * */
public class CalculadoraCientifica extends Calculadora {


/** Metodo para calcular a potencia de um número
 * @param base Base do numero
 * @param expoente Expoente do numero
 * */
	public void potencia (double base, double expoente) {
		double potencia = Math.pow(base, expoente);
		System.out.println(potencia);
}

/** Classe para calcular a raiz quadrada de um número
 * @param numero Numero que vai ser achado a raiz
 * */
	public void raizQuadrada (double numero) {
		double raiz = Math.sqrt(numero);
		System.out.println(raiz);
}

/** Metodo para mostrar que é uma calculadora científica
 * */
	public void exibirInformacoes() {
		System.out.println("Isso é uma calculadora científica!");
}
	
}
