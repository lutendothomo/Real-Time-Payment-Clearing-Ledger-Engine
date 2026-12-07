package za.co.wethinkcode.ledger.rules;

import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;

public class AccountStatusRule implements PaymentRule {

    @Override
    public void check(PaymentRequest request, Ledger ledger) {

        String payerId = request.getPayerAccountId();
        String payeeId = request.getPayeeAccountId();

        Account payer = ledger.getAccount(payerId);
        Account payee = ledger.getAccount(payeeId);

        if (!payer.isActive() || !payee.isActive()) {
            throw new PaymentRejectedException(
                    "ACCOUNT_NOT_ACTIVE",
                    "Payer or payee account is not active"
            );
        }
    }
}