package util;

public class ValidadorUtil {
	
	    public static boolean isCpfValido(String cpf) {
	        if (cpf == null) return false;
	        
	        String apenasNumeros = cpf.replaceAll("\\D", "");
	        
	        return apenasNumeros.length() == 11;
	    }

	    public static boolean isCnpjValido(String cnpj) {
	        if (cnpj == null) return false;
	        
	        String apenasNumeros = cnpj.replaceAll("\\D", "");
	        
	        return apenasNumeros.length() == 14;
	    }
}


