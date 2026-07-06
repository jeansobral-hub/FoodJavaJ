package controller;

import model.Usuario;

public interface AutenticacaoLogin {
    Usuario login(String email, String senha) throws Exception;
}