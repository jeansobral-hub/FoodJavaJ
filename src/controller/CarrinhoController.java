package controller;

import model.Carrinho;
import model.ItemCardapio;
import model.ItemPedido;

public class CarrinhoController {
    private Carrinho carrinhoAtual;

    public CarrinhoController() {
        this.carrinhoAtual = new Carrinho();
    }

    public void adicionarItem(ItemCardapio itemCardapio, int quantidade) {
        ItemPedido novoItem = new ItemPedido(itemCardapio, quantidade);
        carrinhoAtual.adicionarItem(novoItem);
    }

    public void removerItem(ItemPedido itemPedido) {
        carrinhoAtual.removerItem(itemPedido);
    }

    public Carrinho getCarrinho() {
        return carrinhoAtual;
    }

    public void prepararCheckout() throws Exception {
        if (carrinhoAtual.getItens().isEmpty()) {
            throw new Exception("CarrinhoVazioException: Não é possível confirmar um pedido sem itens.");
        }
    }
}

