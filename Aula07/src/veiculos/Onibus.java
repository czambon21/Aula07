package veiculos;

public class Onibus extends Veiculo {

	private int numPassageiros;

	public Onibus(String marca, int velocidade, int numPassageiros) {
		super(marca, velocidade);
		this.numPassageiros = numPassageiros;
	}

	public int getNumPassageiros() {
		return numPassageiros;
	}

	public void setNumPassageiros(int numPassageiros) {
		this.numPassageiros = numPassageiros;
	}
	
	public void acelerar() {
		this.velocidade = velocidade + 20;
		System.out.println(
		"Velocidade atual do ônibus: " + velocidade);
	}
	
	public void frear() {
		this.velocidade = velocidade - 10;
		System.out.println(
		"Velocidade atual do ônibus: " + velocidade);
	}

	@Override
	public void mostrarDados() {
		// TODO Auto-generated method stub
		
	}

}
