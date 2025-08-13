package poo;

public class ObjetosPessoa {

	public static void main(String[] args) {
	Pessoa pessoa1 = new Pessoa(); //colocação das pessoas
	Pessoa pessoa2 = new Pessoa();
	
	pessoa1.setNome("Tom Cruise"); //está editando e "setando" os dados
	pessoa1.setIdade(60);
	pessoa1.setEndereco("california, USA");
	pessoa1.setProfissao("ator");
	pessoa1.setRg("123");
	pessoa1.setCpf("12344");
	
	pessoa2.setNome("Messi");
	pessoa2.setIdade(38);
	pessoa2.setEndereco("miami, USA");
	pessoa2.setProfissao("jogador de Futebol");
	pessoa2.setRg("1234");
	pessoa2.setCpf("12345");
	
	System.out.println("----- OBJETO 1 -----");
	System.out.println(pessoa1.getNome());
	System.out.println(pessoa1.getIdade());
	System.out.println(pessoa1.getEndereco());
	System.out.println(pessoa1.getProfissao());
	System.out.println(pessoa1.getRg());
	System.out.println(pessoa1.getCpf());
	
	System.out.println("----- OBJETO 2 -----");
	System.out.println(pessoa2.getNome());
	System.out.println(pessoa2.getIdade());
	System.out.println(pessoa2.getEndereco());
	System.out.println(pessoa2.getProfissao());
	System.out.println(pessoa2.getRg());
	System.out.println(pessoa2.getCpf());

	}

}
