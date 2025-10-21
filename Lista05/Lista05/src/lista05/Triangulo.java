package lista05;
/** Classe para representar um Triangulo
 * Classe herdada da classe principal FormaGeometrica
* */
public class Triangulo extends FormaGeometrica {
	
	//Atributos
	private double base, altura, ladoA, ladoB, ladoC;

	/** Metodo construtor da classe Triangulo
	 * @param base Base do triangulo
	 * @param altura Altura do traingulo
	 * @param ladoA Primeiro lado do triangulo
	 * @param ladoB Segundo lado do triangulo
	 * @param ladoC Terceiro lado do triangulo
	* */
	public Triangulo(double base, double altura, double ladoA, double ladoB, double ladoC) {
		super();
		this.base = base;
		this.altura = altura;
		this.ladoA = ladoA;
		this.ladoB = ladoB;
		this.ladoC = ladoC;
	}
	/** Metodo para calcular area do triangulo
	 * @return area do triangulo
	* */
	@Override
	public double calcularArea() {
		return  ((base * altura) / 2);
	}
	/** Metodo para calcular o perimetro do triangulo
	 * @return perimetro do triangulo
	* */
	@Override
	public double calcularPerimetro() {
		return (ladoA +ladoB + ladoC);

}
}
