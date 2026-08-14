package br.edu.fatecpg.SistemaProduto.view;
import br.edu.fatecpg.SistemaProduto.model.Produto;

public class Main {

	public static void main(String[] args) {
		Produto p1 = new Produto ("Bolacha",21.5,80);

		System.out.println("Nome: "+ p1.nome);
		System.out.println("Preço: "+ p1.preco);
		System.out.println("Qtd: "+ p1.qtd);
	}

}
