package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {
    private static class Item {
        final Produto produto;
        int quantidade;
        Item(Produto p, int q) { this.produto = p; this.quantidade = q; }
    }

    private final Map<String, Item> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) throw new QuantidadeInvalidaException("Quantidade inválida");
        String codigo = produto.getCodigo();
        Item it = itens.get(codigo);
        if (it == null) {
            itens.put(codigo, new Item(produto, quantidade));
        } else {
            it.quantidade += quantidade;
        }
    }

    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item it : itens.values()) {
            BigDecimal linha = it.produto.getPrecoUnitario().multiply(new BigDecimal(it.quantidade));
            total = total.add(linha);
        }
        return UtilDinheiro.arredondar2(total);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal subtotal = getSubtotal();
        BigDecimal total = politica.aplicar(subtotal);
        if (total == null) total = BigDecimal.ZERO;
        if (total.compareTo(BigDecimal.ZERO) < 0) return UtilDinheiro.arredondar2(BigDecimal.ZERO);
        return UtilDinheiro.arredondar2(total);
    }

    public int getTotalItens() {
        int soma = 0;
        for (Item it : itens.values()) soma += it.quantidade;
        return soma;
    }
}
