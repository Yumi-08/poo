package poo;

public class Carrinho {
	String cor;
	int rodas;
	String marca;
	String volume;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getRodas() {
		return rodas;
	}

	public void setRodas(int rodas) {
		this.rodas = rodas;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public String carregar() {
		return "carregando";
	}

	public String trancar() {
		return "trancado";
	}

	public String abrirPortas() {
		return "Portas Abertas";
	}

	public String afecharPortas() {
		return "Portas fechadas";
	}
}
