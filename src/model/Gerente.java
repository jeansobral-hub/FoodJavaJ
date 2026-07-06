package model;

public class Gerente extends Usuario {
	
	private String nome;
	
    public Gerente(String nome, String email, String senha) {
        super(email, senha);
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}