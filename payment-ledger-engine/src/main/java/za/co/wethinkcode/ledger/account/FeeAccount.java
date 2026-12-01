package za.co.wethinkcode.ledger.account;

import za.co.wethinkcode.ledger.common.AccountType;
import za.co.wethinkcode.ledger.common.Direction;

public class FeeAccount extends Account{
    public FeeAccount(String accountId, String ownerName, String currency) {
        super(accountId,ownerName,currency);
    }
    public Direction normalSide(){
        return Direction.CREDIT;
    }
    public long overdraftLimitMinor(){
        return 0;
    }


    public AccountType accountType() {
        return AccountType.INCOME;
    }
    @Override
    public String toString(){
        return "Fee" + super.toString();
    }
}