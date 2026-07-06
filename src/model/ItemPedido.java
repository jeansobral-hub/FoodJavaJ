package model;

public class ItemPedido {
    private ItemCardapio itemCardapio;
    private int quantidade;
    private double precoUnitario; 

    public ItemPedido(ItemCardapio itemCardapio, int quantidade) {
        this.itemCardapio = itemCardapio;
        this.quantidade = quantidade;
        this.precoUnitario = itemCardapio.getPreco(); // Fixa o preço no momento do pedido
    }

    public double calcularSubtotal() {
        return quantidade * precoUnitario;
    }

    // Getters e Setters
    public ItemCardapio getItemCardapio() {
    	return itemCardapio; 
    }
    public void setItemCardapio(ItemCardapio itemCardapio) {
    	this.itemCardapio = itemCardapio; 
    }

    public int getQuantidade() {
    	return quantidade; 
    }
    public void setQuantidade(int quantidade) {
    	this.quantidade = quantidade; 
    }

    public double getPrecoUnitario() {
    	return precoUnitario; 
    }
    public void setPrecoUnitario(double precoUnitario) {
    	this.precoUnitario = precoUnitario; 
    }
}