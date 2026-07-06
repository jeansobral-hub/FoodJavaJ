package repository;

import model.Gerente;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GerenteRepository {
    private static final String CAMINHO_ARQUIVO = "data/gerente.json";
    private Gson gson;

    public GerenteRepository() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void salvarTodos(List<Gerente> gerentes) {
        try (Writer writer = new FileWriter(CAMINHO_ARQUIVO)) {
            gson.toJson(gerentes, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Gerente> listarTodos() {
        try (Reader reader = new FileReader(CAMINHO_ARQUIVO)) {
            Type listType = new TypeToken<ArrayList<Gerente>>(){}.getType();
            List<Gerente> gerentes = gson.fromJson(reader, listType);
            return gerentes != null ? gerentes : new ArrayList<>();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}