package cutomexceptions;

public class CompromisedCheque extends RuntimeException {
    public CompromisedCheque(long i) {
        super("Le cheque numero " + i + " n'est plus valide");
    }
}