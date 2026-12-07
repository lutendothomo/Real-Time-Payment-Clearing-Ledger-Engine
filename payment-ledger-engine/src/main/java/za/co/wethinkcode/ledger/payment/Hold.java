package za.co.wethinkcode.ledger.payment;

import za.co.wethinkcode.ledger.common.HoldStatus;
import java.util.UUID;
public class  Hold{
    private final String holdId;
    private final String paymentId;
    private final String accountId;
    private final long amountMinor;
    private HoldStatus status;

    public Hold(String paymentId, String accountId,long amountMinor){
        if(amountMinor <=0){
            throw new IllegalArgumentException("Amount can not be zero or less than zero");

        }
        this.holdId = UUID.randomUUID().toString();
        this.paymentId = paymentId;
        this.accountId = accountId;
        this.amountMinor = amountMinor;
        this.status = HoldStatus.ACTIVE;
    }
    public String getHoldId(){return holdId;}
    public String getPaymentId(){return paymentId;}
    public String getAccountId(){return accountId;}
    public long getAmountMinor(){return amountMinor;}

    public HoldStatus getStatus() {
        return status;
    }
    public boolean isActive() {
        if (status == HoldStatus.ACTIVE) {
            return true;
        } else {
            return false;
        }
    }
    public void capture() {
        if (!isActive()) {
            throw new IllegalStateException("Should be ACTIVE");
        }

        this.status = HoldStatus.CAPTURED;
    }
    public void release(){
        if(isActive()){
            throw new IllegalStateException("Should be ACTIVE");
        }
        this.status = HoldStatus.RELEASED;
    }

}