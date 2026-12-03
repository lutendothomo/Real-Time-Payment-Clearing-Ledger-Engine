package za.co.wethinkcode.ledger.ledger;

import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.exception.AccountNotFoundException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class Ledger {
    private final Map<String, Account> accounts;
    private final List<LedgerTransaction> transactions;
    private final Set<String> reversedIds;

    public Ledger() {
        this.accounts = new HashMap<>();
        this.transactions = new ArrayList<>();
        this.reversedIds = new HashSet<>();
    }


    public synchronized void openAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null");
        }
        String id = account.getAccountId();
        if (accounts.containsKey(id)) {
            throw new IllegalArgumentException("Account already exists: " + id);
        }
        accounts.put(id, account);
    }


    public synchronized Account getAccount(String id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + id);
        }
        return account;
    }


    public synchronized void post(LedgerTransaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null");
        }
        if (findTransaction(transaction.getTransactionId()) != null) {
            throw new IllegalArgumentException(
                    "Transaction already posted: " + transaction.getTransactionId());
        }


        for (LedgerEntry entry : transaction.getEntries()) {
            getAccount(entry.getAccountId());
        }


        List<LedgerEntry> applied = new ArrayList<>();
        try {
            for (LedgerEntry entry : transaction.getEntries()) {
                accounts.get(entry.getAccountId()).applyEntry(entry);
                applied.add(entry);
            }
        } catch (RuntimeException failure) {
            undo(applied);
            throw failure;
        }
        transactions.add(transaction);
    }


    private void undo(List<LedgerEntry> applied) {
        for (int i = applied.size() - 1; i >= 0; i--) {
            LedgerEntry done = applied.get(i);
            LedgerEntry opposite = new LedgerEntry(done.getTransactionId(),
                    done.getAccountId(), done.getAmountMinor(),
                    done.getDirection().opposite());
            accounts.get(done.getAccountId()).applyEntry(opposite);
        }
    }

    public synchronized List<LedgerTransaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }


    public synchronized List<LedgerEntry> getEntriesForAccount(String id) {
        List<LedgerEntry> result = new ArrayList<>();
        for (LedgerTransaction transaction : transactions) {
            for (LedgerEntry entry : transaction.getEntries()) {
                if (entry.getAccountId().equals(id)) {
                    result.add(entry);
                }
            }
        }
        return result;
    }


    public synchronized long balanceAt(String id, Instant when) {
        Account account = getAccount(id);
        long balance = 0;
        for (LedgerEntry entry : getEntriesForAccount(id)) {
            if (entry.getCreatedAt().isAfter(when)) {
                continue;
            }
            if (entry.getDirection() == account.normalSide()) {
                balance += entry.getAmountMinor();
            } else {
                balance -= entry.getAmountMinor();
            }
        }
        return balance;
    }


    public synchronized LedgerTransaction reverse(String transactionId) {
        LedgerTransaction original = findTransaction(transactionId);
        if (original == null) {
            throw new IllegalArgumentException("Transaction not found: " + transactionId);
        }
        if (reversedIds.contains(transactionId)) {
            throw new IllegalStateException("Transaction already reversed: " + transactionId);
        }
        LedgerTransaction reversal = original.reversal();
        post(reversal);
        reversedIds.add(transactionId);
        return reversal;
    }

   
    public synchronized boolean verifyInvariants() {
        long debits = 0;
        long credits = 0;
        for (LedgerTransaction transaction : transactions) {
            debits += transaction.totalDebits();
            credits += transaction.totalCredits();
        }
        if (debits != credits) {
            return false;
        }
        Instant now = Instant.now();
        for (Account account : accounts.values()) {
            if (account.getBalanceMinor() != balanceAt(account.getAccountId(), now)) {
                return false;
            }
        }
        return true;
    }

    private LedgerTransaction findTransaction(String transactionId) {
        for (LedgerTransaction transaction : transactions) {
            if (transaction.getTransactionId().equals(transactionId)) {
                return transaction;
            }
        }
        return null;
    }
}