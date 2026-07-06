package controller;

import java.util.List;

import exception.DocumentoInvalidoException;
import exception.SenhaInvalidaException;
import exception.UsuarioDuplicadoException;
import model.Cliente;
import repository.ClienteRepository;
import util.ValidadorUtil;

public class ClienteController {

    private ClienteRepository clienteRepository;

    public ClienteController() {
        this.clienteRepository = new ClienteRepository();
    }

    public Cliente cadastrarCliente(String nome, String email, String senha, String cpf, String telefone, String endereco) throws Exception {
        validarSenha(senha);

        if (!ValidadorUtil.isCpfValido(cpf)) { 
            throw new DocumentoInvalidoException("CPF com dígitos verificadores incorretos.");
        }

        List<Cliente> clientes = clienteRepository.listarTodos();
        for (Cliente c : clientes) {
            if (c.getEmail().equalsIgnoreCase(email) || c.getCpf().equals(cpf)) {
                throw new UsuarioDuplicadoException("E-mail ou CPF já cadastrado no sistema.");
            }
        }

        Cliente novoCliente = new Cliente(email, senha, nome, cpf, telefone, endereco);
        clientes.add(novoCliente);
        clienteRepository.salvarTodos(clientes);

        return novoCliente;
    }

    private void validarSenha(String senha) throws SenhaInvalidaException {
        if (senha == null || senha.length() < 8 || !senha.matches(".*\\d.*")) {
            throw new SenhaInvalidaException("A senha deve ter no mínimo 8 caracteres e conter pelo menos um numero.");
        }
    }
}