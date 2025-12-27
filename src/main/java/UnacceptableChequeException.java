package cutomexceptions;

public class UnacceptableChequeException extends RuntimeException{
    public UnacceptableChequeException(String message){
        super( "Cheque non acceptable, raison: " + message);
    }
}

