package za.co.wethinkcode.ledger.exception;

public class PaymentRejectedException extends RuntimeException{
    private final String reasonCode;

    public PaymentRejectedException(String reasonCode,String message){
        super(message);
        this.reasonCode = reasonCode;
    }
    public String getReasonCode(){
        return reasonCode;
    }
}