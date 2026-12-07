package za.co.wethinkcode.ledger.payment;

import java.time.Instant;
import java.util.UUID;

public class Payment{

    private final String paymentId;
    private final PaymentRequest request;
    private PaymentState state;
    private String failureReason;
    private String ledgerTransactionId;
    private final  Instant createdAt;
    private  Instant updatedAt;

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
        this.updatedAt = this.createdAt;

    }
    public String getPaymentId(){
        return paymentId;
    }
    public PaymentRequest getRequest(){return request;}
    public PaymentState getState(){return state;}
    public String getFailureReason(){return failureReason;}
    public String getLedgerTransactionId(){return ledgerTransactionId;}
    public  Instant getCreatedAt(){return createdAt;}
    public Instant getUpdatedAt(){return updatedAt;}

    public void transitionTo(PaymentState next) {
        if (!state.canTransitionTo(next)) {
            throw new IllegalStateException(
                    "Cannot move from " + state + " to " + next);
        }
        this.state = next;
        this.updatedAt = Instant.now();
    }

    public void reject(String reasonCode){
        transitionTo(PaymentState.REJECTED);
        this.failureReason = reasonCode;

    }
    public void fail(String reason){
        transitionTo(PaymentState.FAILED);
        this.failureReason = reason;
    }
    public void attachLedgerTransaction(String id){
        this.ledgerTransactionId = id;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", state=" + state +
                '}';
    }
}