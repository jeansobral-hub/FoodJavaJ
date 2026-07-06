package controller;

import model.Gerente;
import repository.GerenteRepository;

public class GerenteController {

    private GerenteRepository gerenteRepository;

    public GerenteController() {
        this.gerenteRepository = new GerenteRepository();
    }

    public boolean isGerenteConfigurado() {
        try {
            java.util.List<Gerente> listaDeGerentes = gerenteRepository.listarTodos();
            
            return listaDeGerentes != null && !listaDeGerentes.isEmpty();
            
        } catch (Exception e) {
            return false;
        }
    }

    public Gerente cadastrar(String nome, String email, String senha) throws Exception {
        
    	Gerente novoGerente = new Gerente(nome, email, senha);

        java.util.List<Gerente> listaDeGerentes = gerenteRepository.listarTodos();

        listaDeGerentes.add(novoGerente);

        gerenteRepository.salvarTodos(listaDeGerentes);

        return novoGerente;
    }
    
    public Gerente configurarAcessoGerente(String email, String senha) throws Exception {
        if (senha.length() < 8) {
            throw new IllegalArgumentException("A senha deve conter pelo menos 8 caracteres.");
        }

        Gerente novoGerente = new Gerente("Administrador", email, senha);

        java.util.List<Gerente> listaDeGerentes = gerenteRepository.listarTodos();
        listaDeGerentes.add(novoGerente);
        gerenteRepository.salvarTodos(listaDeGerentes);

        return novoGerente;
    }
}