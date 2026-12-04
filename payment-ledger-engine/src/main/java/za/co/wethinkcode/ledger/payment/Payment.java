package za.co.wethinkcode.ledger.payment;

import java.time.Instant;
import java.util.UUID;

public class Payment{

    private final String paymentId;
    private final PaymentRequest request;
    private PaymentState state;
    private String failureReason;
    private String ledgerTransactionId;
    private Instant createdAt;
    private  Instant updateAt;

    public Payment(PaymentRequest request){
        if (request == null) {
            throw new IllegalArgumentException("request must not be null");
        }
        this.paymentId = UUID.randomUUID().toString();
        this.request = request;
        this.state = PaymentState.RECEIVED;
        this.failureReason = null;
        this.ledgerTransactionId = null;
        this.createdAt = Instant.now();
        this.updateAt = this.createdAt;

    }
    public String getPaymentId(){
        return paymentId;
    }
    public PaymentRequest getRequest(){return request;}
    public PaymentState getState(){return state;}
    public String getFailureReason(){return failureReason;}
    public String getLedgerTransactionId(){return ledgerTransactionId;}
    public  Instant getCreatedAt(){return createdAt;}
    public Instant getUpdateAt(){return updateAt;}

    public void transitionTo(PaymentState next){
        if(){
            throw new IllegalStateException();
        }
    }
}