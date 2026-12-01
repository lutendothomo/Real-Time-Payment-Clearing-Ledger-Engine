package za.co.wethinkcode.ledger.ledger;

import za.co.wethinkcode.ledger.common.Direction;

import javax.naming.InsufficientResourcesException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class LedgerTransaction {
    private final String transactionId;
    private  final String reference;
    private final List<LedgerEntry> entries;
    private final Instant createdAt;

    public LedgerTransaction(String transactionId,String reference,List<LedgerEntry> entries){
        if(entries == null || entries.size() < 2){
            throw new IllegalArgumentException("A transaction needs at least 2 entries ");
        }
        for(LedgerEntry entry : entries){
            if(!entry.getTransactionId().equals(transactionId)){
                throw new IllegalArgumentException("Entry belongs to a different transaction");
            }
        }
        this.transactionId = transactionId;
        this.reference = reference;
        this.entries = List.copyOf(entries);
        this.createdAt = Instant.now();
        if(!isBalanced()){
            throw new IllegalArgumentException(" Total debits must equal total credits");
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
    public Instant getCreatedAt(){
        return createdAt;
    }

    public long totalDebits(){
        long total = 0;
        for(LedgerEntry entry :entries){
            if(entry.getDirection() == Direction.DEBIT){
                total += entry.getAmountMinor();
            }
        }
        return total;
    }
    public long totalCredits() {
        long total = 0;
        for (LedgerEntry entry : entries) {
            if (entry.getDirection() == Direction.CREDIT) {
                total += entry.getAmountMinor();
            }
        }
        return total;
    }
    public boolean isBalanced(){
        return totalDebits() == totalCredits();

    }
    public LedgerTransaction reversal(){
        String newId = UUID.randomUUID().toString();
        List<LedgerEntry>flipped = new ArrayList<>();
        for (LedgerEntry entry: entries){
            flipped.add(new LedgerEntry(newId, entry.getAccountId(), entry.getAmountMinor(), entry.getDirection().opposite()));
        }
        return new LedgerTransaction(newId, "REVERSAL:" + transactionId, flipped);
    }



}