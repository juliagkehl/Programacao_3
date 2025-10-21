package lista05;

/**Classe para representar funcionários
 * */
public class Funcionario {

	protected String nome;
	protected double salario;
	
	/**Metodo construtor da classe Funcionario
	 * @param nome Nome do
	 * */
	public Funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}
	
	
	public double calcularBonus() {
		double bonus = 0;
		bonus = this.salario * 0.10;
		this.salario = this.salario + bonus;
		return this.salario;
		
		}
	public void dadosRH() {
		System.out.println("Nome: " + this.nome);
		System.out.println("Salario: " + this.salario);
		System.out.println("Salário com bônus: " + this.calcularBonus());
		
	}
}
