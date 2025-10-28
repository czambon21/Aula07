package veiculos;

public abstract class Veiculo {
	private String marca;
	protected int velocidade;
	
	public Veiculo(String marca, int velocidade) {
		this.marca = marca;
		this.velocidade = velocidade;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}

	public void aumentaVelocidade() {
		System.out.println("acelerando");
	}
	
//	public void acelerar() {
//		this.velocidade = velocidade + 10;
//		System.out.println(
//		"Velocidade atual: " + velocidade);
//	}
//	
//	public void frear() {
//		this.velocidade = velocidade - 5;
//		System.out.println(
//		"Velocidade atual: " + velocidade);
//	}
	
	public abstract void mostrarDados() ;
	
	
	
	
	
	
	
}
