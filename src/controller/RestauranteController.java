package controller;

import exception.DocumentoInvalidoException;
import model.Restaurante;
import repository.RestauranteRepository;
import util.ValidadorUtil;

public class RestauranteController {

    private RestauranteRepository restauranteRepository;
    
    public RestauranteController() {
        this.restauranteRepository = new RestauranteRepository();
    }

    public boolean isRestauranteConfigurado() {
        try {
            Restaurante rest = restauranteRepository.carregar();
            return rest != null && rest.getCnpj() != null && !rest.getCnpj().trim().isEmpty();
        } catch (Exception e) {
            return false; 
        }
    }

    public Restaurante configurarRestaurante(String nomeFantasia, String cnpj, String enderecoCompleto,
                                             String telefone, String categoriaCulinaria) throws Exception {
        
        if (!ValidadorUtil.isCnpjValido(cnpj)) {
            throw new DocumentoInvalidoException("CNPJ com dígitos verificadores incorretos.");
        }

        Restaurante restaurante = new Restaurante(nomeFantasia, cnpj, enderecoCompleto, telefone, categoriaCulinaria);
        restauranteRepository.salvar(restaurante);

        return restaurante;
    }
}