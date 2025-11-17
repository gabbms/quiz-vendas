package br.icev.vendas;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;


class ProdutoTeste {

    @Test
    void criaProdutoValido() {
        Produto p = new Produto("SKU-1", "Camiseta", new BigDecimal("49.90"));
        if (!"SKU-1".equals(p.getCodigo())) throw new RuntimeException("codigo diferente");
        if (!"Camiseta".equals(p.getNome())) throw new RuntimeException("nome diferente");
        if (p.getPrecoUnitario() == null || p.getPrecoUnitario().compareTo(new BigDecimal("49.90")) != 0)
            throw new RuntimeException("preço diferente");
    }

    @Test
    void naoPermitePrecoNegativoOuNulo() {
        try {
            new Produto("X", "Y", new BigDecimal("-1.00"));
            throw new RuntimeException("esperava IllegalArgumentException para preco negativo");
        } catch (IllegalArgumentException e) {

        }
        try {
            new Produto("X", "Y", null);
            throw new RuntimeException("esperava NullPointerException para preco nulo");
        } catch (NullPointerException e) {

        }
    }

    @Test
    void igualdadePorCodigo() {
        Produto a = new Produto("ABC", "Qualquer", new BigDecimal("10.00"));
        Produto b = new Produto("ABC", "Outro", new BigDecimal("99.99"));
        if (!a.equals(b)) throw new RuntimeException("Produtos com mesmo codigo devem ser iguais");
        if (a.hashCode() != b.hashCode()) throw new RuntimeException("hashCode deve ser igual para mesmo codigo");
    }
}
