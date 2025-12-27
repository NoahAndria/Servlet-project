package cutomexceptions;

public class ChequeMontantException extends RuntimeException {
    public ChequeMontantException(String message) {
        super(message);
    }
}
