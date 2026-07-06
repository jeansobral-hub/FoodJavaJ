package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.Pedido;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {

    private static final String CAMINHO_ARQUIVO = "data/pedidos.json";
    
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new util.LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();

    public PedidoRepository() {
        try {
            File arquivo = new File(CAMINHO_ARQUIVO);
            if (!arquivo.exists()) {
                arquivo.getParentFile().mkdirs();
                arquivo.createNewFile();
                try (Writer writer = new FileWriter(arquivo)) {
                    gson.toJson(new ArrayList<Pedido>(), writer);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao inicializar o ficheiro de pedidos: " + e.getMessage());
        }
    }

    public List<Pedido> listarTodos() {
        File arquivo = new File(CAMINHO_ARQUIVO);
        if (!arquivo.exists() || arquivo.length() == 0) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(arquivo)) {
            Type type = new TypeToken<ArrayList<Pedido>>(){}.getType();
            List<Pedido> lista = gson.fromJson(reader, type);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void salvarTodos(List<Pedido> pedidos) {
        File arquivo = new File(CAMINHO_ARQUIVO);
        try (Writer writer = new FileWriter(arquivo)) {
            gson.toJson(pedidos, writer);
        } catch (IOException e) {
            System.out.println("Erro ao gravar os pedidos no ficheiro JSON: " + e.getMessage());
        }
    }
}