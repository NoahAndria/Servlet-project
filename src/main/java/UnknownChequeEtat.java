package cutomexceptions;
import info.Cheque;

public class UnknownChequeEtat extends RuntimeException {
    public UnknownChequeEtat(Cheque c) {
        super("Could not find this Cheque in cheque Etat , cheque numero: " + c.getNumero());
    }
}