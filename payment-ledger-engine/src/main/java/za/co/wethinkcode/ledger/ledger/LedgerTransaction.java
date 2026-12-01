package za.co.wethinkcode.ledger.ledger;

import java.time.Instant;
import java.util.Collections;
import java.util.List;

public class LedgerTransaction {
    private final String transactionId;
    private  final String reference;
    private final List<LedgerEntry> entries;
    private final Instant createdAt;

    public LedgerTransaction(String transactionId,String reference,List<LedgerEntry> entries){
        if(entries < 2){
            throw new IllegalArgumentException(" ");
        }
        if(entries == transactionId || totaldebits == totalcredits){
            throw new IllegalArgumentException(" ");

        }
    }
    public String getTransactionId(){
        return transactionId;
    }
    public String getReference(){
        return reference;
    }
    public List<LedgerEntry> getEntries(){
        return Collections.unmodifiableList(entries);
    }

}