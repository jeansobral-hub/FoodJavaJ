package controller;

import java.util.List;

import exception.ItemVinculadoException;
import exception.PrecoInvalidoException;
import model.CategoriaItem;
import model.ItemCardapio;
import repository.CardapioRepository;
import repository.PedidoRepository;

public class CardapioController {
    private CardapioRepository cardapioRepository;
    private PedidoRepository pedidoRepository;

    public CardapioController() {
        this.cardapioRepository = new CardapioRepository();
        this.pedidoRepository = new PedidoRepository();
    }

    public ItemCardapio cadastrarItem(String id, String nome, String descricao, double preco, 
                                      model.CategoriaItem categoria, 
                                      boolean disponivel) throws Exception {
        if (preco <= 0) {
            throw new PrecoInvalidoException("Preço do item do cardápio não pode ser menor ou igual a zero.");
        }

        List<ItemCardapio> itens = cardapioRepository.listarTodos();
        
        ItemCardapio item = new ItemCardapio(id, nome, descricao, preco, categoria, disponivel);
        
        itens.add(item);
        cardapioRepository.salvarTodos(itens);

        return item;
    }

    public void excluirItem(String idItem) throws Exception {
        
        List<ItemCardapio> itens = cardapioRepository.listarTodos();
        boolean removido = itens.removeIf(item -> item.getId().equals(idItem));

        if (removido) {
            cardapioRepository.salvarTodos(itens);
        } else {
            throw new Exception("Item não encontrado para exclusão.");
        }
    }

    public List<ItemCardapio> listarCardapio() {
        return cardapioRepository.listarTodos();
    }

    public void importarCardapioJSON(String caminhoArquivo) throws Exception {
        java.io.File arquivo = new java.io.File(caminhoArquivo);
        if (!arquivo.exists()) {
            throw new java.io.FileNotFoundException("Arquivo de importação não encontrado.");
        }
        
        com.google.gson.Gson gson = new com.google.gson.Gson();
        try (java.io.Reader reader = new java.io.FileReader(arquivo)) {
            java.lang.reflect.Type listType = new com.google.gson.reflect.TypeToken<java.util.ArrayList<ItemCardapio>>(){}.getType();
            List<ItemCardapio> novosItens = gson.fromJson(reader, listType);
            
            if (novosItens != null) {
                List<ItemCardapio> atuais = cardapioRepository.listarTodos();
                atuais.addAll(novosItens);
                cardapioRepository.salvarTodos(atuais);
            }
        }
    }
}