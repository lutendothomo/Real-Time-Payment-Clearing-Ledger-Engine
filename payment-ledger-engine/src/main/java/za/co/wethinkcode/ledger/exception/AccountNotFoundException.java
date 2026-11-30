package za.co.wethinkcode.ledger.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String message){
        super(message);

    }
}