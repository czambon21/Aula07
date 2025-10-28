package veiculos;

public class Carro extends Veiculo {
	
	// ******* comentei aqui ******
	
	private int numPortas;
	private int numPassageiros;
	
	public Carro(String marca, int velocidade, int numPortas, int numPassageiros) {
		super(marca, velocidade);
		this.numPortas = numPortas;
		this.numPassageiros = numPassageiros;
	}
	
	public int getNumPortas() {
		return numPortas;
	}
	public void setNumPortas(int numPortas) {
		this.numPortas = numPortas;
	}
	public int getNumPassageiros() {
		return numPassageiros;
	}
	public void setNumPassageiros(int numPassageiros) {
		this.numPassageiros = numPassageiros;
	}
	
	public void acelerar() {
		this.velocidade = velocidade + 100;
		System.out.println(
		"Velocidade atual do carro: " + velocidade);
	}
	
	public void frear() {
		this.velocidade = velocidade - 50;
		System.out.println(
		"Velocidade atual do carro: " + velocidade);
	}
	
	public void mostrarDados() {
//		super.mostrarDados();
		System.out.println("Número portas: " + numPassageiros);
		System.out.println("Número de passageiros: " + numPassageiros);
		System.out.println("-----");
	}
}









