package controller;

import model.Usuario;
import repository.UsuarioRepository;

public class LoginController implements AutenticacaoLogin {

    private UsuarioRepository usuarioRepository;

    public LoginController() {
        this.usuarioRepository = new UsuarioRepository();
    }

    @Override
    public Usuario login(String email, String senha) throws Exception {
        Usuario usuario = usuarioRepository.buscarPorEmail(email);
        
        if (usuario != null && usuario.getSenha().equals(senha)) {
            return usuario;
        }
        
        throw new Exception("E-mail ou senha incorretos.");
    }
}