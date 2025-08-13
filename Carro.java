package poo;

public class Carro {
	String cor;
	int rodas;
	String marca;
	String combustivel;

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

	public String getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}

	public String acelerar() {
		return "Acelerando";
	}

	public String estacionar() {
		return "estacionar";
	}

	public String acionarLimpador() {
		return "Limpador ligado";
	}

	public int acionarTurbo() {
		return 125;
	}
}
