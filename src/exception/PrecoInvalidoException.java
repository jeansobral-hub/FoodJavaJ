package exception;

@SuppressWarnings("serial")
public class PrecoInvalidoException extends Exception {
    public PrecoInvalidoException(String message) {
        super(message);
    }
}