package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;


class CarrinhoTeste {

    private static Produto p(String codigo, String nome, String preco) {
        return new Produto(codigo, nome, new BigDecimal(preco));
    }

    @Test
    void somaItensComArredondamento() throws QuantidadeInvalidaException {
        Carrinho c = new Carrinho();
        c.adicionar(p("A","Item A","1.115"), 2);
        c.adicionar(p("B","Item B","17.67"), 1);
        if (c.getSubtotal() == null || c.getSubtotal().compareTo(new BigDecimal("19.90")) != 0)
            throw new RuntimeException("subtotal incorreto");
    }

    @Test
    void naoPermiteQuantidadeInvalida() {
        Carrinho c = new Carrinho();
        try {
            c.adicionar(p("A","Item A","10.00"), 0);
            throw new RuntimeException("esperava QuantidadeInvalidaException para 0");
        } catch (QuantidadeInvalidaException e) {

        }
        try {
            c.adicionar(p("A","Item A","10.00"), -1);
            throw new RuntimeException("esperava QuantidadeInvalidaException para -1");
        } catch (QuantidadeInvalidaException e) {

        }
    }

    @Test
    void acumulaQuantidadeMesmoCodigo() throws QuantidadeInvalidaException {
        Carrinho c = new Carrinho();
        c.adicionar(p("A","Item A","5.00"), 1);
        c.adicionar(p("A","Item A","5.00"), 3);
        if (c.getTotalItens() != 4) throw new RuntimeException("total itens incorreto");
        if (c.getSubtotal() == null || c.getSubtotal().compareTo(new BigDecimal("20.00")) != 0)
            throw new RuntimeException("subtotal incorreto apos acumulo");
    }

    @Test
    void aplicaDescontoUmaUnicaVezENuncaNegativo() throws QuantidadeInvalidaException {
        Carrinho c = new Carrinho();
        c.adicionar(p("A","Item A","50.00"), 1);

        PoliticaDesconto dezPorCento = subtotal -> subtotal.multiply(new BigDecimal("0.90"));
        if (c.getTotalCom(dezPorCento).compareTo(new BigDecimal("45.00")) != 0)
            throw new RuntimeException("desconto 10% incorreto");

        PoliticaDesconto louco = subtotal -> new BigDecimal("-9999");
        if (c.getTotalCom(louco).compareTo(new BigDecimal("0.00")) != 0)
            throw new RuntimeException("total nao deve ser negativo");
    }
}
