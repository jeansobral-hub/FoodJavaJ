package exception;

@SuppressWarnings("serial")
public class UsuarioDuplicadoException extends Exception {
    public UsuarioDuplicadoException(String message) {
        super(message);
    }
}