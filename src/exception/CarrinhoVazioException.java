package exception;

@SuppressWarnings("serial")
public class CarrinhoVazioException extends Exception {
    public CarrinhoVazioException(String message) {
        super(message);
    }
}