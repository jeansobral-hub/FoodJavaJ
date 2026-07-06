package view;

import java.util.List;

import model.Cliente;
import model.Pedido;
import repository.PedidoRepository;
import util.DataUtil;

public class HistoricoView {
    private Cliente cliente;
    private PedidoRepository pedidoRepository; 
    public HistoricoView(Cliente cliente) {
        this.cliente = cliente;
        this.pedidoRepository = new PedidoRepository();
    }

    public void exibir() {
        System.out.println("\n=== MEU HISTÓRICO DE PEDIDOS ===");
        
        List<Pedido> todosPedidos = pedidoRepository.listarTodos();
        boolean encontrou = false;

        for (Pedido p : todosPedidos) {
            if (p.getCliente().getEmail().equals(cliente.getEmail())) {
                encontrou = true;
                System.out.println("Pedido [" + p.getId() + "] - Data: " + DataUtil.formatarDataHora(p.getDataHora()));
                System.out.println("Status: " + p.getStatus() + " | Total: R$ " + p.getValorTotal());
                System.out.println("-----------------------------------------");
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum pedido encontrado no histórico ainda.");
        }
    }
}