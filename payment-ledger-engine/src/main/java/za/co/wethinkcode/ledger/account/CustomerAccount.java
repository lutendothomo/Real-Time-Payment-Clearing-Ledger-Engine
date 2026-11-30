package za.co.wethinkcode.ledger.account;

import za.co.wethinkcode.ledger.common.AccountType;
import za.co.wethinkcode.ledger.common.Direction;
import za.co.wethinkcode.ledger.exception.InsufficientFundsException;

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

    public long getPaymentLimitMinor(){
        return paymentLimitMinor;
    }
    public long getHeldMinor(){
        return heldMinor;
    }
    public long getAvailableMinor(){
        return getBalanceMinor() - heldMinor;
    }
    public void  reserve(long amount){
        if(amount <=0 ){
            throw new IllegalArgumentException("Amount can not be negative or equal to zero");
        }
        if(amount > getAvailableMinor()){
            throw new InsufficientFundsException(" amount exceeds available balance");
        }
        heldMinor += amount;
    }
    public void releaseReserve(long amount ){
        if(amount <= 0){
            throw new IllegalArgumentException("amount can not be zero or less");
        }
        if(amount > heldMinor){
            throw new IllegalStateException(" it cannot exceed heldminor");
        }
        heldMinor -= amount;

    }
    @Override
    public Direction normalSide(){
        return  Direction.CREDIT;
    }
    @Override
    public long overdraftLimitMinor(){
        return 0;
    }
    @Override
    public AccountType accountType(){
        return AccountType.LIABILITY;
    }

    @Override
    public String toString() {
        return "Customer" + super.toString();
    }

}