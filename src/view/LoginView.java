package view;

import java.util.Scanner;

import controller.LoginController;
import model.Cliente;
import model.Gerente;
import model.Usuario;

public class LoginView {
    private Scanner scanner = new Scanner(System.in);
    private LoginController loginController = new LoginController();

    public void exibir() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        try {
            Usuario usuario = loginController.login(email, senha);
            System.out.println("Login realizado com sucesso! Bem-vindo, " + usuario.getEmail());
            
            if (usuario instanceof Gerente) {
                new MenuGerenteView().exibir();
            } else if (usuario instanceof Cliente) {
            		new MenuClienteView((Cliente) usuario).exibir();
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}