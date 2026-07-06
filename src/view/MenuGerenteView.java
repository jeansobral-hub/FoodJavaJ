package view;

import java.util.Scanner;

public class MenuGerenteView {
    private Scanner scanner = new Scanner(System.in);

    public void exibir() {
        while (true) {
            System.out.println("\n=== PAINEL DO GERENTE ===");
            System.out.println("1. Gerenciar Cardápio");
            System.out.println("2. Acompanhar Pedidos (Painel)");
            System.out.println("0. Fazer Logout");
            System.out.print("Opção: ");
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    new CardapioView().exibirModoGerente();
                    break;
                case "2":
                    new PainelGerenteView().exibir();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}