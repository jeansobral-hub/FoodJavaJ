package view;

import java.util.Scanner;

import controller.CarrinhoController;
import model.Cliente;

public class MenuClienteView {
    private Scanner scanner = new Scanner(System.in);
    private Cliente clienteLogado;
    private CarrinhoController carrinhoController; 
    public MenuClienteView(Cliente cliente) {
        this.clienteLogado = cliente;
        this.carrinhoController = new CarrinhoController();
    }

    public void exibir() {
        while (true) {
            System.out.println("\n=== MENU CLIENTE ===");
            System.out.println("1. Ver Cardápio e Pedir");
            System.out.println("2. Meu Carrinho (" + carrinhoController.getCarrinho().getItens().size() + " itens)");
            System.out.println("3. Histórico de Pedidos");
            System.out.println("0. Fazer Logout");
            System.out.print("Opção: ");
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    new CardapioView().exibirModoCliente(carrinhoController);
                    break;
                case "2":
                    new CarrinhoView(clienteLogado, carrinhoController).exibir();
                    break;
                case "3":
                    new HistoricoView(clienteLogado).exibir();
                    break;
                case "0":
                    System.out.println("Sessão terminada.");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}