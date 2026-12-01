package za.co.wethinkcode.ledger.account;

import za.co.wethinkcode.ledger.common.AccountType;
import za.co.wethinkcode.ledger.common.Direction;

public class SettlementAccount extends Account{

    public SettlementAccount (String accountId, String ownerName, String currency) {
        super(accountId,ownerName,currency);
    }

    public Direction normalSide(){
        return Direction.DEBIT;
    }
    public long overdraftLimitMinor(){
        return Long.MAX_VALUE;
    }


    public AccountType accountType() {
        return AccountType.ASSET ;
    }
    @Override
    public String toString(){
        return "Settlement" + super.toString();
    }
}