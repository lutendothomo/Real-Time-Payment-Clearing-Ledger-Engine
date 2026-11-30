package za.co.wethinkcode.ledger.exception;

public class InsufficientFundsException extends  RuntimeException{
    public InsufficientFundsException(String message) {
        super(message);
    }
}