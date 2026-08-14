package br.edu.fatecpg.SistemaPagamento.model;

public class PagamentoCartao extends Pagamento {

    @Override
    public void processarPagamento() {
        System.out.println("Processando pagamento via cartão de crédito");
    }
}