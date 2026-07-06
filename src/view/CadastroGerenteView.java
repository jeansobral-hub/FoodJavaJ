package view;
	
import controller.GerenteController;
import java.util.Scanner;

public class CadastroGerenteView {

    private GerenteController gerenteController;

    public CadastroGerenteView() {
        this.gerenteController = new GerenteController();
    }

    	public void exibir() {
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);

        System.out.println("\n===========================================");
        System.out.println("===         CADASTRO DE GERENTE         ===");
        System.out.println("===========================================");

        while (true) {
            try {
                System.out.print("Nome Completo: ");
                String nome = scanner.nextLine();

                System.out.print("E-mail: ");
                String email = scanner.nextLine();

                System.out.print("Defina a Senha: ");
                String senha = scanner.nextLine();

                if (nome.trim().isEmpty() || email.trim().isEmpty() || senha.trim().isEmpty()) {
                    System.out.println("\n❌ [ERRO] Todos os campos (Nome, E-mail e Senha) são obrigatórios!");
                    System.out.println("-----------------------------------------------------------");
                    continue; 
                }

                gerenteController.cadastrar(nome, email, senha);

                System.out.println("\n✔ Gerente cadastrado com sucesso!");
                break; 
            } catch (Exception e) {
                System.out.println("\n❌ [ERRO NO CADASTRO] " + e.getMessage());
                System.out.println("Por favor, tente preencher os dados novamente.");
                System.out.println("-----------------------------------------------------------");
            }
        }
    }
}