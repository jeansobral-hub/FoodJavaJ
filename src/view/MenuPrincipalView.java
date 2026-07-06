package view;

import java.util.Scanner;

import controller.RestauranteController;

public class MenuPrincipalView {
    private Scanner scanner = new Scanner(System.in);
    private RestauranteController restauranteController = new RestauranteController();

    public void iniciar() {
        System.out.println("=== BEM-VINDO AO FOODJAVA ===");
        
        try {
            if (!restauranteController.isRestauranteConfigurado()) {
                System.out.println("Nenhum restaurante configurado. Redirecionando para a configuração inicial...");
                new RestauranteView().exibir();
            }
        } catch (Exception e) {
            System.out.println("Erro ao verificar o estado do restaurante: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Fazer Login");
            System.out.println("2. Cadastrar Cliente");
            System.out.println("3. Cadastrar Gerente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    new LoginView().exibir();
                    break;
                case "2":
                    new CadastroClienteView().exibir();
                    break;
                case "3":
                    new CadastroGerenteView().exibir(); 
                    break;
                case "0":
                    System.out.println("A encerrar o menu principal...");
                    return;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }
}