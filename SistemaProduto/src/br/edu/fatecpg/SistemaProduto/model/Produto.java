package br.edu.fatecpg.SistemaProduto.model;

public class Produto {
	
	public String nome;
	public Double preco;
	public int qtd;
	
public Produto(String nome){
	this.nome= nome;
}
public Produto(String nome,Double preco){
	this.nome= nome;
	this.preco= preco;
}
public Produto(String nome,Double preco, int qtd){
	this.nome= nome;
	this.preco= preco;
	this.qtd= qtd;
	
}
}
