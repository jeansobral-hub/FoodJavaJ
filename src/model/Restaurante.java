package model;

public class Restaurante {
	
	    private String nomeFantasia;
	    private String cnpj;
	    private String enderecoCompleto;
	    private String telefone;
	    private String categoriaCulinaria;
	    
	    public Restaurante() {
	    	
	    }

	    public Restaurante(String nomeFantasia, String cnpj, String enderecoCompleto, String telefone, String categoriaCulinaria) {
	        this.nomeFantasia = nomeFantasia;
	        this.cnpj = cnpj;
	        this.enderecoCompleto = enderecoCompleto;
	        this.telefone = telefone;
	        this.categoriaCulinaria = categoriaCulinaria;
	    }

	    // Getters e Setters para todos os atributos
	    public String getNomeFantasia() {
	    	return nomeFantasia; 
	    }
	    public void setNomeFantasia(String nomeFantasia) {
	    	this.nomeFantasia = nomeFantasia; 
	    }
	    public String getCnpj() {
	    	return cnpj; 
	    }
	    public void setCnpj(String cnpj) {
	    	this.cnpj = cnpj; 
	    }

	    public String getEnderecoCompleto() {
	    	return enderecoCompleto; 
	    }
	    public void setEnderecoCompleto(String enderecoCompleto) {
	    	this.enderecoCompleto = enderecoCompleto; 
	    }

	    public String getTelefone() {
	    	return telefone; 
	    }
	    public void setTelefone(String telefone) {
	    	this.telefone = telefone; 
	    }

	    public String getCategoriaCulinaria() {
	    	return categoriaCulinaria; 
	    }
	    public void setCategoriaCulinaria(String categoriaCulinaria) {
	    	this.categoriaCulinaria = categoriaCulinaria; 
	    }
}