package veiculos;

public class Executa {

	public static void main(String[] args) {
		Carro c = new Carro("Honda", 100, 4, 5);
		Moto m = new Moto("Honda", 100, 150);
		Onibus o = new Onibus("Scania", 100, 180);

		c.acelerar();

		System.out.println("-----");

		m.acelerar();
		System.out.println("-----");

		o.acelerar();
		System.out.println("-----");

		
		c.mostrarDados();

		m.mostrarDados();
		System.out.println("-----");

		o.mostrarDados();
		System.out.println("-----");

	}

}
