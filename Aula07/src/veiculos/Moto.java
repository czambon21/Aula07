package veiculos;

public class Moto extends Veiculo implements IVeiculo, Conducao{
	
	private int cilindradas;
	
	public Moto(String marca, int velocidade, int cilindradas) {
		super(marca, velocidade);
		this.cilindradas = cilindradas;
	}

	public int getCilindradas() {
		return cilindradas;
	}

	public void setCilindradas(int cilindradas) {
		this.cilindradas = cilindradas;
	}

	public void mostrarDados() {
		System.out.println("Cilindradas: " + cilindradas);
		System.out.println("Velocidade da moto: " + velocidade);
		System.out.println("-----");
	}

	@Override
	public void freiar() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void buzinar() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viajar() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void acelerar() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void metodoConducao() {
		// TODO Auto-generated method stub
		
	}
	
}
