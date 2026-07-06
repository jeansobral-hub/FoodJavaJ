package exception;

@SuppressWarnings("serial")
public class DocumentoInvalidoException extends Exception {
    public DocumentoInvalidoException(String message) {
        super(message);
    }
}