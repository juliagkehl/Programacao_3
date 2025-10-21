package lista05;

/** Classe principal para representar uma forma geométrica
 * */
public class FormaGeometrica {
	
	/** Metodo para calcular Area 
	 * como nao tem valores retorna 0
	 * */
	public double calcularArea () {
		System.out.println("Calculo da área não especificado");
		return 0;
		
	}
	/** Metodo para calcular Perimetro
	 * como nao tem valores retorna 0
	 * */
	public double calcularPerimetro() {
		System.out.println("Cálculo do perimetro não especificado");
		return 0;
		
	}
	/** Metodo para imprimir área e perímetro do retangulo
	 * */
	public void dados() {
		System.out.println("Area: " + calcularArea());
		System.out.println("Perimetro: " + calcularPerimetro());
	}
}
