package za.co.wethinkcode.ledger.payment;

public enum PaymentState {
    RECEIVED,
    VALIDATED,
    AUTHORIZED,
    CLEARED,
    SETTLED,
    REJECTED,
    FAILED,
    REVERSED;



}