package view;

import java.util.List;
import java.util.Scanner;

import controller.CardapioController;
import controller.CarrinhoController;
import model.CategoriaItem;
import model.ItemCardapio;

public class CardapioView {

    private CardapioController cardapioController;
    private Scanner scanner;

    public CardapioView() {
        this.cardapioController = new CardapioController();
        this.scanner = new Scanner(System.in);
    }

    public void exibirModoCliente(CarrinhoController carrinhoController) {
        while (true) {
            System.out.println("\n=== CARDÁPIO DE REFEIÇÕES ===");
            List<ItemCardapio> itens = cardapioController.listarCardapio();

            if (itens.isEmpty()) {
                System.out.println("Nenhum item disponível no cardápio no momento.");
                System.out.println("0. Voltar");
            } else {
                for (ItemCardapio item : itens) {
                    if (item.isDisponivel()) {
                        System.out.println("[" + item.getId() + "] " + item.getNome() + " - " + item.getDescricao() + " | R$ " + item.getPreco());
                    }
                }
                System.out.println("\nDigite o ID do item para adicionar ao carrinho ou '0' para voltar.");
            }

            System.out.print("Escolha: ");
            String escolha = scanner.nextLine();

            if (escolha.equals("0")) {
                return; 
            }


            ItemCardapio itemSelecionado = itens.stream()
                    .filter(item -> item.getId().equalsIgnoreCase(escolha) && item.isDisponivel())
                    .findFirst()
                    .orElse(null);

            if (itemSelecionado != null) {
                System.out.print("Quantidade desejada: ");
                try {
                    int quantidade = Integer.parseInt(scanner.nextLine());
                    if (quantidade > 0) {
                        carrinhoController.adicionarItem(itemSelecionado, quantidade); 
                        System.out.println(quantidade + "x " + itemSelecionado.getNome() + " adicionado(s) ao carrinho!");
                    } else {
                        System.out.println("Quantidade deve ser maior que zero.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Quantidade inválida.");
                }
            } else {
                if (!escolha.isEmpty() && !escolha.equals("0")) {
                    System.out.println("Item inválido ou indisponível!");
                }
            }
        }
    }

    public void exibirModoGerente() {
        while (true) {
            System.out.println("\n=== GERENCIAR CARDÁPIO ===");
            System.out.println("1. Cadastrar Novo Item");
            System.out.println("2. Excluir Item do Cardápio");
            System.out.println("3. Listar Itens Atuais");
            System.out.println("0. Voltar ao Menu Anterior");
            System.out.print("Opção: ");
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1": menuCadastrarItem(); break;
                case "2": menuExcluirItem(); break;
                case "3": menuListarItens(); break;
                case "0": return;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    private void menuCadastrarItem() {
        try {
            System.out.println("\n--- Cadastrar Item ---");
            System.out.print("ID do Item: "); 
            String id = scanner.nextLine();
            System.out.print("Nome do Item: "); 
            String nome = scanner.nextLine();
            System.out.print("Descrição: "); 
            String descricao = scanner.nextLine();
            System.out.print("Preço: "); 
            double preco = Double.parseDouble(scanner.nextLine());
            
            System.out.println("Selecione a Categoria:");
            for (CategoriaItem cat : CategoriaItem.values()) { System.out.println("- " + cat.name()); }
            System.out.print("Categoria: ");
            CategoriaItem categoria = CategoriaItem.valueOf(scanner.nextLine().toUpperCase());

            System.out.print("Disponível? (true/false): "); boolean disponivel = Boolean.parseBoolean(scanner.nextLine());

            cardapioController.cadastrarItem(id, nome, descricao, preco, categoria, disponivel);
            System.out.println("Item cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    private void menuExcluirItem() {
        try {
            System.out.print("Digite o ID do item para remover: ");
            cardapioController.excluirItem(scanner.nextLine());
            System.out.println("Item removido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }

    private void menuListarItens() {
        System.out.println("\n--- Itens no Cardápio ---");
        List<ItemCardapio> itens = cardapioController.listarCardapio();
        for (ItemCardapio item : itens) {
            System.out.println("[" + item.getId() + "] " + item.getNome() + " - R$ " + item.getPreco() + " (Disp: " + item.isDisponivel() + ")");
        }
    }
}