package cutomexceptions;
public class ChequeNumberNotFound extends RuntimeException {

    public ChequeNumberNotFound(long nb) {
        super("Could not find Cheque with number: " + nb);
    }
}
