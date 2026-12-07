package za.co.wethinkcode.ledger.rules;

import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;

public interface PaymentRule {

    void check(PaymentRequest request, Ledger ledger);

}