package cutomexceptions;
import java.sql.Date;
import info.Cheque;

public class ExpiredChequeException  extends RuntimeException {

    public ExpiredChequeException (Cheque c) {
       
        super("Cheque numero "+ c.getNumero() + " already expired on: " + c.getDateValidite());
    }
}
