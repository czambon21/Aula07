package veiculos;

public interface IVeiculo {
	
	void freiar();
	
	abstract void acelerar();
	
	public abstract void buzinar();
	
	void viajar();
	
	default void pagarPedagio() {
		
	}
	

}
