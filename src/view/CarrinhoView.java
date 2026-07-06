
package view;

import java.util.Scanner;

import controller.CarrinhoController;
import controller.PedidoController;
import model.Cliente;
import model.ItemPedido;
import model.Pedido;
import repository.PedidoRepository;

public class CarrinhoView {
    private Scanner scanner = new Scanner(System.in);
    private Cliente cliente;
    private CarrinhoController carrinhoController;
    private PedidoController pedidoController;

    public CarrinhoView(Cliente cliente, CarrinhoController carrinhoController) {
        this.cliente = cliente;
        this.carrinhoController = carrinhoController;
        this.pedidoController = new PedidoController();
    }

    public void exibir() {
        System.out.println("\n=== MEU CARRINHO ===");
        
        if (carrinhoController.getCarrinho().getItens().isEmpty()) {
            System.out.println("O seu carrinho está vazio.");
            return;
        }

        for (ItemPedido ip : carrinhoController.getCarrinho().getItens()) {
            System.out.println(ip.getQuantidade() + "x " + ip.getItemCardapio().getNome() + " - Subtotal: R$ " + String.format("%.2f", ip.calcularSubtotal()));
        }
        System.out.println("Total a pagar: R$ " + String.format("%.2f", carrinhoController.getCarrinho().calcularTotal()));
        
        System.out.println("\n1. Finalizar Pedido");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        String op = scanner.nextLine();
        
        if (op.equals("1")) {
            try {
                carrinhoController.prepararCheckout(); 
                
                PedidoRepository repo = new PedidoRepository();
                int totalPedidosExistentes = repo.listarTodos().size();
                String idPedido = String.valueOf(totalPedidosExistentes + 1); 
                
                double total = carrinhoController.getCarrinho().calcularTotal();
                
                Pedido novoPedido = new Pedido(idPedido, cliente, carrinhoController.getCarrinho().getItens(), total);
                
                pedidoController.salvarNovoPedido(novoPedido);
                carrinhoController.getCarrinho().limparCarrinho(); 
                
                System.out.println("Pedido confirmado com sucesso! Número do Pedido: " + idPedido);
            } catch (Exception e) {
                System.out.println("Erro ao finalizar: " + e.getMessage());
            }
        }
    }
}