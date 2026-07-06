package controller;

import java.util.List;

import model.Pedido;
import model.StatusPedido;
import repository.PedidoRepository;

public class PedidoController {

    private PedidoRepository pedidoRepository;

    public PedidoController() {
        this.pedidoRepository = new PedidoRepository();
    }

    public void salvarNovoPedido(Pedido pedido) {
        List<Pedido> pedidos = pedidoRepository.listarTodos();
        pedidos.add(pedido);
        pedidoRepository.salvarTodos(pedidos);
    }

    public void avancarStatus(Pedido pedido) throws Exception {
        StatusPedido statusAtual = pedido.getStatus();

        switch (statusAtual) {
            case AGUARDANDO_CONFIRMACAO:
                pedido.setStatus(StatusPedido.CONFIRMADO);
                break;
            case CONFIRMADO:
                pedido.setStatus(StatusPedido.EM_PREPARO);
                break;
            case EM_PREPARO:
                pedido.setStatus(StatusPedido.SAIU_PARA_ENTREGA);
                break;
            case SAIU_PARA_ENTREGA:
                pedido.setStatus(StatusPedido.ENTREGUE);
                break;
            case ENTREGUE:
            case CANCELADO:
                throw new Exception("Tentativa de alterar o status para um estado final ou inválido.");
        }

        atualizarNaLista(pedido);
    }

    public void cancelarPedido(Pedido pedido) throws Exception {
        if (pedido.getStatus() == StatusPedido.ENTREGUE) {
            throw new Exception("Não é possível cancelar um pedido que já foi entregue.");
        }
        
        pedido.setStatus(StatusPedido.CANCELADO);
        atualizarNaLista(pedido);
    }

    private void atualizarNaLista(Pedido pedidoAtualizado) {
        List<Pedido> pedidos = pedidoRepository.listarTodos();
        
        for (int i = 0; i < pedidos.size(); i++) {
            if (pedidos.get(i).getId().equals(pedidoAtualizado.getId())) {
                pedidos.set(i, pedidoAtualizado);
                break;
            }
        }
        
        pedidoRepository.salvarTodos(pedidos);
    }
}