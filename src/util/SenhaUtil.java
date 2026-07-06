package util;

import java.util.Base64;

public class SenhaUtil {
	
    public static String gerarHash(String senha) {
        if (senha == null) return null;
        return Base64.getEncoder().encodeToString(senha.getBytes());
    }
    
    public static boolean verificarSenha(String senhaDigitada, String senhaArmazenada) {
        if (senhaDigitada == null || senhaArmazenada == null) return false;
        
        String hashDigitado = gerarHash(senhaDigitada);
        return hashDigitado.equals(senhaArmazenada);
    }
}


