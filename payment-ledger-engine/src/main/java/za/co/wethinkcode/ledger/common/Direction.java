package za.co.wethinkcode.ledger.common;

public enum Direction {
    DEBIT,
    CREDIT;
    public Direction opposite() {
        return this == DEBIT ? CREDIT : DEBIT;
    }
}