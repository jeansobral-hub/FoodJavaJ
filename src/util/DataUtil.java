package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DataUtil {
	    
	    public static String formatarDataHora(LocalDateTime dataHora) {
	        if (dataHora == null) return "Sem data";
	        
	        return dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
	    }
}

