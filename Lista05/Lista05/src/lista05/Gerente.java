package lista05;

public class Gerente extends Funcionario{

	public Gerente(String nome, double salario) {
		super(nome, salario);
	}

	@Override
	public double calcularBonus() {
		double bonus = 0;
		bonus = this.salario * 0.15;
		this.salario = this.salario + bonus;
		return this.salario;
	}
	
	@Override
		public void dadosRH() {
			System.out.println("Nome: " + this.nome);
			System.out.println("Salario: " + this.salario);
			System.out.println("Salário com bônus: " + this.calcularBonus());
			
		}

}

