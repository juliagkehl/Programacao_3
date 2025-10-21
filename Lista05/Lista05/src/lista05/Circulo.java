package lista05;
/** Classe para representar um circulo
 * Classe herdada da classe FormaGeometrica
* */
public class Circulo extends FormaGeometrica {
	
	private double raio;
	
	/** Metodo construtor da classe Circulo
	 * */
	public Circulo(double raio) {
		super();
		this.raio = raio;
	}
	/**Metodo para calcular area do circulo
	 * @return Area do circulo
	 * */
	@Override
	public double calcularArea() {
		return (3.14 * raio * raio);
	}
	/** Método para calcular perimetro do circulo
	 * @return Perimetro do circulo
	 * */
	@Override
	public double calcularPerimetro() {
		return (2 * 3.14 *raio);

}
}
