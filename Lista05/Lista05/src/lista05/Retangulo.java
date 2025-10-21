package lista05;

/** Classe para representar um retangulo
 * Classe herdada da classe principal Forma Geometrica
 * */
public class Retangulo extends FormaGeometrica {
	
	private double base, altura;

	/** Metodo construtor da classe Retangulo
	 * @param base Base do retangulo
	 * @param altura Altura do retangulo
	 * */
	public Retangulo(double base, double altura) {
		super();
		this.base = base;
		this.altura = altura;
	}
	/** Metodo para calcular area do retangulo
	@return area Area do retangulo
	 * */
	@Override
	public double calcularArea() {
		return base * altura;
	}
	/** Metodo para calcular area do retangulo
	@return perimetro do retangulo
	 * */
	@Override
	public double calcularPerimetro() {
		return (2 * (base +altura));
	}
	//Getters e Setters
	public double getBase() {
		return base;
}

	public void setBase(double base) {
		this.base = base;
}

	public double getAltura() {
		return altura;
}

	public void setAltura(double altura) {
		this.altura = altura;
}
	
	

}
