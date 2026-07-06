package view;

import controller.RestauranteController;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=============================");
        System.out.println("      SISTEMA FOODJAVA...    ");
        System.out.println("=============================");

        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        RestauranteController restauranteController = new RestauranteController();

        if (!restauranteController.isRestauranteConfigurado()) { 
            
            while (true) {
                try {
                    System.out.println("\n===========================================");
                    System.out.println("===   CONFIGURAÇÃO INICIAL DO RESTAURANTE   ===");
                    System.out.println("===========================================");
                    System.out.println("Nenhum restaurante localizado. Insira os dados obrigatórios:");
                    
                    System.out.print("Nome do Restaurante: ");
                    String nomeFantasia = scanner.nextLine();
                    
                    System.out.print("CNPJ: ");
                    String cnpj = scanner.nextLine();
                    
                    System.out.print("Endereço Completo: ");
                    String enderecoCompleto = scanner.nextLine();
                    
                    System.out.print("Telefone/Contato: ");
                    String telefone = scanner.nextLine();
                    
                    System.out.print("Categoria Culinária: ");
                    String categoriaCulinaria = scanner.nextLine();
                    

                    restauranteController.configurarRestaurante(
                        nomeFantasia, cnpj, enderecoCompleto, telefone, categoriaCulinaria
                    );
                    
                    System.out.println("\n✔ Restaurante configurado e salvo com sucesso!");
                    break; 

                } catch (Exception e) {
                    System.out.println("\n❌ [ERRO NO CADASTRO] " + e.getMessage());
                    System.out.println("Por favor, preencha os dados novamente com um CNPJ válido.");
                    System.out.println("-----------------------------------------------------------");
                }
            }
        }

        try {
            MenuPrincipalView menuPrincipal = new MenuPrincipalView();
            menuPrincipal.iniciar(); 

        } catch (Exception e) {
            System.err.println("\n[ERRO CRÍTICO] Ocorreu uma falha inesperada no sistema.");
            System.err.println("Detalhes do erro: " + e.getMessage());
            e.printStackTrace();

        } finally { 
            System.out.println("\n=================================");
            System.out.println(" Obrigado por utilizar o FoodJava! ");
            System.out.println("=================================");
        }
    }
}