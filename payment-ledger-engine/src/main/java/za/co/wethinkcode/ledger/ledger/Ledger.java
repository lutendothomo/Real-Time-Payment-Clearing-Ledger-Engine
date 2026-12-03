package za.co.wethinkcode.ledger.ledger;

import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.exception.AccountNotFoundException;

import java.util.*;

public class Ledger{
    private Map<String, Account> accounts;
    private List<LedgerTransaction>transactions;
    private Set<String>reversedIds;

    public Ledger(){
        this.accounts = new HashMap<>();
        this.transactions = new ArrayList<>();
        this.reversedIds = new HashSet<>();
    }
    public synchronized void openAccount(Account account) {
        Account account = accounts.get(id);
        if(accounts.containsKey(id)){
            throw new IllegalArgumentException("Account already exists:" + id);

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


    


}