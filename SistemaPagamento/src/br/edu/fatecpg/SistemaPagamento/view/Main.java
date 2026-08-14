package br.edu.fatecpg.SistemaPagamento.view;
import br.edu.fatecpg.SistemaPagamento.model.Pagamento;
import br.edu.fatecpg.SistemaPagamento.model.PagamentoCartao;
import br.edu.fatecpg.SistemaPagamento.model.PagamentoBoleto;

public class Main {

    public static void main(String[] args) {

        Pagamento p1 = new PagamentoCartao();
        p1.processarPagamento();

        Pagamento p2 = new PagamentoBoleto();
        p2.processarPagamento();
    }
}