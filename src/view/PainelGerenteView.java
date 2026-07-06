package view;

import controller.PedidoController;
import model.Pedido;
import repository.PedidoRepository;

import java.util.List;
import java.util.Scanner;

public class PainelGerenteView {

    private PedidoController pedidoController;
    private PedidoRepository pedidoRepository;
    private Scanner scanner;

    public PainelGerenteView() {
        this.pedidoController = new PedidoController();
        this.pedidoRepository = new PedidoRepository();
        this.scanner = new Scanner(System.in);
    }

    	public void exibir() {
        List<Pedido> pedidos = pedidoRepository.listarTodos();
        gerenciarPedidosActivos(pedidos);
    }

    public void gerenciarPedidosActivos(List<Pedido> pedidos) {
        if (pedidos == null || pedidos.isEmpty()) {
            System.out.println("Nenhum pedido registado no sistema.");
        } else {
            System.out.println("--- Pedidos Activos ---");
            for (Pedido p : pedidos) {
                System.out.println("[" + p.getId() + "] " + p.getCliente().getNome() + " - Status: " + p.getStatus() + " - R$ " + p.getValorTotal());
            }
        }

        System.out.println("\n1. Avançar status de um pedido");
        System.out.println("2. Cancelar um pedido");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        String op = scanner.nextLine();

        if (op.equals("1") || op.equals("2")) {
            System.out.print("Introduza o ID do pedido: ");
            String idPedido = scanner.nextLine();

            Pedido pedidoAlvo = pedidos.stream().filter(p -> p.getId().equals(idPedido)).findFirst().orElse(null);

            if (pedidoAlvo != null) {
                try {
                    if (op.equals("1")) {
                        pedidoController.avancarStatus(pedidoAlvo);
                        System.out.println("Status do pedido avançado com sucesso para: " + pedidoAlvo.getStatus());
                    } else {
                        pedidoController.cancelarPedido(pedidoAlvo);
                        System.out.println("Pedido cancelado com sucesso!");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            } else {
                System.out.println("Pedido não encontrado!");
            }
        }
    }
}