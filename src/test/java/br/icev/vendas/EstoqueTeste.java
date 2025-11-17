package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;
import org.junit.jupiter.api.Test;


class EstoqueTeste {

    @Test
    void adicionaEConsultaEstoque() throws QuantidadeInvalidaException {
        Estoque est = new Estoque();
        est.adicionarEstoque("SKU", 10);
        if (est.getDisponivel("SKU") != 10) throw new RuntimeException("estoque diferente");
    }

    @Test
    void naoAceitaQuantidadeZeroOuNegativa() {
        Estoque est = new Estoque();
        try {
            est.adicionarEstoque("SKU", 0);
            throw new RuntimeException("esperava QuantidadeInvalidaException para 0");
        } catch (QuantidadeInvalidaException e) {

        }
        try {
            est.adicionarEstoque("SKU", -5);
            throw new RuntimeException("esperava QuantidadeInvalidaException para -5");
        } catch (QuantidadeInvalidaException e) {

        }
    }

    @Test
    void reservarReduzEstoqueELimita() throws QuantidadeInvalidaException, SemEstoqueException {
        Estoque est = new Estoque();
        est.adicionarEstoque("SKU", 5);
        est.reservar("SKU", 3);
        if (est.getDisponivel("SKU") != 2) throw new RuntimeException("estoque apos reserva incorreto");
        try {
            est.reservar("SKU", 3);
            throw new RuntimeException("esperava SemEstoqueException");
        } catch (SemEstoqueException e) {

        }
    }
}
