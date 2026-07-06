package exception;

@SuppressWarnings("serial")
public class SenhaInvalidaException extends Exception {
    public SenhaInvalidaException(String message) {
        super(message);
    }
}