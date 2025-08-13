package poo;

public class ObjetoCarrinho {

	public static void main(String[] args) {
		Carrinho Carrinho1 = new Carrinho();
		Carrinho Carrinho2 = new Carrinho();

		Carrinho1.setCor("Cinza");
		Carrinho1.setRodas(4);
		Carrinho1.setMarca("TES");
		Carrinho1.setVolume("grande");

		Carrinho2.setCor("Vermelho");
		Carrinho2.setRodas(4);
		Carrinho2.setMarca("ETS");
		Carrinho2.setVolume("grande");

		System.out.println("----- CARRINHO 1 -----");
		System.out.println(Carrinho1.getCor());
		System.out.println(Carrinho1.getRodas());
		System.out.println(Carrinho1.getMarca());
		System.out.println(Carrinho1.getVolume());
		System.out.println(Carrinho1.abrirPortas());

		System.out.println("----- CARRINHO 2 -----");
		System.out.println(Carrinho2.getCor());
		System.out.println(Carrinho2.getRodas());
		System.out.println(Carrinho2.getMarca());
		System.out.println(Carrinho2.getVolume());
		System.out.println(Carrinho2.abrirPortas());

	}

}
