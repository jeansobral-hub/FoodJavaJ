package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.ItemCardapio;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CardapioRepository {
    private static final String CAMINHO_ARQUIVO = "data/cardapio.json";
    private Gson gson;

    public CardapioRepository() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void salvarTodos(List<ItemCardapio> itens) {
        try (Writer writer = new FileWriter(CAMINHO_ARQUIVO)) {
            gson.toJson(itens, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<ItemCardapio> listarTodos() {
        try (Reader reader = new FileReader(CAMINHO_ARQUIVO)) {
            Type listType = new TypeToken<ArrayList<ItemCardapio>>(){}.getType();
            List<ItemCardapio> itens = gson.fromJson(reader, listType);
            return itens != null ? itens : new ArrayList<>();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}