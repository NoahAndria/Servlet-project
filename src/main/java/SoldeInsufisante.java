package cutomexceptions;
import  info.Cheque;

public class SoldeInsufisante extends RuntimeException {
    public SoldeInsufisante(Cheque c) {
        super("La solde du compte est insuffisante pour le cheque numero:" + c.getNumero());
    }
}