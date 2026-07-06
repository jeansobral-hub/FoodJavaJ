package model;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<ItemPedido> itens;

    public Carrinho() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
    }

    public void removerItem(ItemPedido item) {
        this.itens.remove(item);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::calcularSubtotal).sum();
    }

    public void limparCarrinho() {
        this.itens.clear();
    }

    public List<ItemPedido> getItens() {
        return itens;
    }
}
