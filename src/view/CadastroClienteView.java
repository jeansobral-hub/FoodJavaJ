package view;

import java.util.Scanner;

import controller.ClienteController;

public class CadastroClienteView {
    private Scanner scanner = new Scanner(System.in);
    private ClienteController clienteController = new ClienteController();

    public void exibir() {
        System.out.println("\n=== CADASTRO DE CLIENTE ===");
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("E-mail: ");
            String email = scanner.nextLine();
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            System.out.print("CPF (somente números): ");
            String cpf = scanner.nextLine();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();

            clienteController.cadastrarCliente(nome, email, senha, cpf, telefone, endereco);
            System.out.println("Cliente cadastrado com sucesso! Faça login para continuar.");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }
}