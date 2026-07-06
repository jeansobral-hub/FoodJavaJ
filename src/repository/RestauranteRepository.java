 package repository;

 import model.Restaurante;
 import com.google.gson.Gson;
 import com.google.gson.GsonBuilder;
 import java.io.*;
 import java.nio.file.Files;
 import java.nio.file.Paths;

public class RestauranteRepository {
	    private static final String CAMINHO_ARQUIVO = "data/restaurante.json";
	    private Gson gson;

	    public RestauranteRepository() {
	        this.gson = new GsonBuilder().setPrettyPrinting().create();
	        try {
	            Files.createDirectories(Paths.get("data"));
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public void salvar(Restaurante restaurante) {
	        try (Writer writer = new FileWriter(CAMINHO_ARQUIVO)) {
	            gson.toJson(restaurante, writer);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public Restaurante carregar() {
	        try (Reader reader = new FileReader(CAMINHO_ARQUIVO)) {
	            return gson.fromJson(reader, Restaurante.class);
	        } catch (FileNotFoundException e) {
	            return null; 
	        } catch (IOException e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	}