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

    public boolean canTransitionTo(PaymentState next){
        return switch (this) {
            case RECEIVED   -> next == VALIDATED || next == REJECTED;
            case VALIDATED  -> next == AUTHORIZED || next == REJECTED;
            case AUTHORIZED -> next == CLEARED || next == FAILED;
            case CLEARED    -> next == SETTLED || next == REVERSED;
            case SETTLED    -> next == REVERSED;
            case REJECTED, FAILED, REVERSED -> false;
        };
    }
    public boolean isTerminal() {
        return this == REJECTED || this == FAILED || this == REVERSED;
    }



}