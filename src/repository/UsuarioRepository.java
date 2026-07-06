package repository;

import java.util.List;

import model.Cliente;
import model.Gerente;
import model.Usuario;

public class UsuarioRepository {

    private ClienteRepository clienteRepository;
    private GerenteRepository gerenteRepository;

    public UsuarioRepository() {
        this.clienteRepository = new ClienteRepository();
        this.gerenteRepository = new GerenteRepository();
    }

    public Usuario buscarPorEmail(String email) {
        if (email == null) {
            return null;
        }
        List<Gerente> gerentes = gerenteRepository.listarTodos();
        for (Gerente gerente : gerentes) {
            if (email.equalsIgnoreCase(gerente.getEmail())) {
                return gerente;
            }
        }

        List<Cliente> clientes = clienteRepository.listarTodos();
        for (Cliente cliente : clientes) {
            if (email.equalsIgnoreCase(cliente.getEmail())) {
                return cliente;
            }
        }

        return null;
    }
}

