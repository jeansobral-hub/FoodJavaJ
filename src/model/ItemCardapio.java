package model;

public class ItemCardapio {
    private String id;
    private String nome;
    private String descricao;
    private double preco;
    private CategoriaItem categoria;
    private boolean disponivel;

    public ItemCardapio(String id, String nome, String descricao, double preco, CategoriaItem categoria, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = disponivel;
    }

    // Getters e Setters
    public String getId() {
    	return id; 
    }
    public void setId(String id) {
    	this.id = id; 
    }

    public String getNome() {
    	return nome; 
    }
    public void setNome(String nome) {
    	this.nome = nome; 
    }

    public String getDescricao() {
    	return descricao; 
    }
    public void setDescricao(String descricao) {
    	this.descricao = descricao; 
    }

    public double getPreco() {
    	return preco; 
    }
    public void setPreco(double preco) {
    	this.preco = preco; 
    }

    public CategoriaItem getCategoria() {
    	return categoria; 
    }
    public void setCategoria(CategoriaItem categoria) {
    	this.categoria = categoria; 
    }

    public boolean isDisponivel() {
    	return disponivel; 
    }
    public void setDisponivel(boolean disponivel) {
    	this.disponivel = disponivel; 
    }
}