package view;

import java.util.Scanner;

import controller.GerenteController;
import controller.RestauranteController;

public class RestauranteView {
    private Scanner scanner = new Scanner(System.in);
    private RestauranteController restController = new RestauranteController();
    private GerenteController gerenteController = new GerenteController();

    public void exibir() {
        System.out.println("\n=== CONFIGURAÇÃO INICIAL DO RESTAURANTE ===");
        try {
            System.out.print("Nome Fantasia: ");
            String nome = scanner.nextLine();
            System.out.print("CNPJ (somente números): ");
            String cnpj = scanner.nextLine();
            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            System.out.print("Categoria Culinária: ");
            String categoria = scanner.nextLine();
            
            System.out.println("\n--- Dados de Acesso do Gerente ---");
            System.out.print("E-mail: ");
            String email = scanner.nextLine();
            System.out.print("Senha (min. 8 caracteres, com número): ");
            String senha = scanner.nextLine();

            restController.configurarRestaurante(nome, cnpj, endereco, telefone, categoria);
            gerenteController.configurarAcessoGerente(email, senha);
            
            System.out.println("Restaurante e Gerente configurados com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}