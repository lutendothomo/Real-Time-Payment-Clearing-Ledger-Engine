package za.co.wethinkcode.ledger.payment;
import java.util.Objects;

public class PaymentRequest   {
    private final String idempotencyKey;
    private final String payerAccountId;
    private final String payeeAccountId;
    private final long amountMinor;
    private final String currency;
    private final String reference;

    public PaymentRequest(String idempotencyKey,String payerAccountId,String payeeAccountId,long amountMinor,String currency, String reference){
        requireText(idempotencyKey, "idempotencyKey");
        requireText(payerAccountId, "payerAccountId");
        requireText(payeeAccountId, "payeeAccountId");
        requireText(currency, "currency");

        if(amountMinor <= 0){
            throw new IllegalArgumentException(" Payer and payee cannot be the same account");
        }

       if (payeeAccountId.equals(payeeAccountId)){
           throw new IllegalArgumentException("Payer and payee cannot be the same account ");
       }
        this.idempotencyKey = idempotencyKey;
        this.amountMinor = amountMinor;
        this.payeeAccountId = payeeAccountId;
        this.payerAccountId =payerAccountId;
        this.currency =currency;
        this.reference = reference;

    }
    private static void requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be null or blank");
        }
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getPayerAccountId() {
        return payerAccountId;
    }

    public String getPayeeAccountId() {
        return payeeAccountId;
    }

    public long getAmountMinor() {
        return amountMinor;
    }

    public String getCurrency() {
        return currency;
    }

    public String getReference() {
        return reference;
    }
    public String requestHash(){
        return payerAccountId + "|" + payeeAccountId + "|" + amountMinor
                + "|" + currency + "|" + Objects.toString(reference, "");
    }
}