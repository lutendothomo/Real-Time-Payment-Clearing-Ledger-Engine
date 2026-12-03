package za.co.wethinkcode.ledger.account;

import za.co.wethinkcode.ledger.common.AccountStatus;
import za.co.wethinkcode.ledger.common.AccountType;
import za.co.wethinkcode.ledger.common.Direction;
import za.co.wethinkcode.ledger.exception.InsufficientFundsException;
import za.co.wethinkcode.ledger.ledger.LedgerEntry;




public abstract class Account{
    private final String accountId;
    private final String ownerName;
    private final String currency;
    private AccountStatus status;
    private long balanceMinor;

    public Account(String accountId, String ownerName, String currency) {
        this.accountId = requireText(accountId, "accountId");
        this.ownerName = requireText(ownerName, "ownerName");
        this.currency = requireText(currency, "currency");
        this.status= AccountStatus.ACTIVE;
        this.balanceMinor = 0;
    }

    private static String requireText(String value, String name){
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException(name + " must not be null or blank");
        }
        return value;
    }

    public String getAccountId() {
        return accountId;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public String getCurrency(){
        return currency;
    }

    public AccountStatus getStatus() {
        return status;
    }
    public long getBalanceMinor(){
        return balanceMinor;
    }
    public boolean isActive(){
        return status == AccountStatus.ACTIVE;

    }
    public void freeze(){
        if(status == AccountStatus.CLOSED){
            throw  new IllegalStateException(" Can not freeze a  closed account");
        }
        this.status =AccountStatus.FROZEN;

    }

    public void unfreeze(){
        if(status == AccountStatus.CLOSED){
            throw new IllegalStateException("Cannot unfreeze a closed account");
        }
        this.status = AccountStatus.ACTIVE;
    }
    public void close(){
        if(balanceMinor != 0){
            throw new IllegalStateException("Cannot close an account with a non-zero balance ");
        }
        status = AccountStatus.CLOSED;

    }
    public void applyEntry(LedgerEntry entry){
        if(!isActive()){
            throw new IllegalStateException("Account" + accountId + " is not active");
        }
        long delta;
        if (entry.getDirection() == normalSide()) {
            delta = entry.getAmountMinor();
        } else {
            delta = -entry.getAmountMinor();
        }
        long newBalance = balanceMinor + delta;
        if (newBalance < - overdraftLimitMinor()){
            throw new InsufficientFundsException(" Funds are insuffienct funds ");
        }
        balanceMinor = newBalance;
    }

    @Override
    public String toString() {
        return accountId + " (" + ownerName + ", " + accountType() + ")";            // was run together
    }
    public abstract Direction normalSide();
    public abstract long overdraftLimitMinor();
    public abstract AccountType accountType();
}