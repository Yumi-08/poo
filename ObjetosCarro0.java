package poo;
public class ObjetosCarro0 {

	public static void main(String[] args) {
		Carro Carro1 = new Carro(); // colocação das pessoas
		Carro Carro2 = new Carro();

		Carro1.setCor("Amarelo");
		Carro1.setRodas(4);
		Carro1.setMarca("Toyota");
		Carro1.setCombustivel("gasolina");

		Carro2.setCor("Vermelho");
		Carro2.setRodas(4);
		Carro2.setMarca("Mercedes");
		Carro2.setCombustivel("alcool");

		System.out.println("----- CARRO 1 -----");
		System.out.println(Carro1.getCor());
		System.out.println(Carro1.getRodas());
		System.out.println(Carro1.getMarca());
		System.out.println(Carro1.getCombustivel());
		System.out.println(Carro1.acelerar());

		System.out.println("----- CARRO 2 -----");
		System.out.println(Carro2.getCor());
		System.out.println(Carro2.getRodas());
		System.out.println(Carro2.getMarca());
		System.out.println(Carro2.getCombustivel());
		System.out.println(Carro2.acionarLimpador());
	}

}
