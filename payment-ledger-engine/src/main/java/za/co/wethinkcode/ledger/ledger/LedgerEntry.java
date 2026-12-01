package za.co.wethinkcode.ledger.ledger;

import za.co.wethinkcode.ledger.common.Direction;

import java.time.Instant;
import java.util.UUID;



public class LedgerEntry{
    private final String entryId;
    private final String transactionId;
    private final String accountId;
    private final long amountMinor;
    private final Direction direction;
    private final Instant createdAt;

    public LedgerEntry(String transactionId, String accountId,
                       long amountMinor, Direction direction) {
        if (transactionId == null || transactionId.isBlank()
                || accountId == null || accountId.isBlank()
                || direction == null) {
            throw new IllegalArgumentException("Values cannot be null or blank");
        }
        if (amountMinor <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.entryId = UUID.randomUUID().toString();
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amountMinor = amountMinor;
        this.direction = direction;
        this.createdAt = Instant.now();
    }




    public String getEntryId() {
        return entryId;
    }
    public String getTransactionId(){
        return transactionId;
    }
    public String getAccountId(){
        return accountId;
    }
    public long getAmountMinor(){
        return amountMinor;
    }

    public Direction direction(){
        return direction;
    }

    public Instant getCreateAt(){
        return createdAt;
    }
    @Override
    public  String toString(){
        return accountId + direction + amountMinor;
    }


}