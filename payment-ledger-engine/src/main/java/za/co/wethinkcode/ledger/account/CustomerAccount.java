package za.co.wethinkcode.ledger.account;

public class CustomerAccount extends Account{
    private final long paymentLimitMinor;
    private long heldMinor;


    public CustomerAccount(String accountId, String ownerName, String currency , long paymentLimitMinor){
        super(accountId, ownerName,currency);
        if (paymentLimitMinor < 0) {
            throw new IllegalArgumentException("paymentLimitMinor must not be negative");
        }
        this.paymentLimitMinor = paymentLimitMinor;
        this.heldMinor = 0;
    }
}