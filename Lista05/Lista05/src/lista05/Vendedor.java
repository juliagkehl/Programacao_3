package lista05;

public class Vendedor extends Funcionario {

	private double totalDeVendas;
	
					
	public Vendedor(String nome, double salario, double totalDeVendas) {
		super(nome, salario);
		this.totalDeVendas = totalDeVendas;
	}

	public double calcularBonus() {
		double bonus = 0;
		bonus = this.totalDeVendas * 0.05;
		this.salario = this.salario + bonus;
		return this.salario;
		
		}
	@Override
	public void dadosRH() {
		System.out.println("Nome: " + this.nome);
		System.out.println("Salario: " + this.salario);
		System.out.println("Salário com bônus (comissão): " + this.calcularBonus());
		
	}
	}
	
