package za.co.wethinkcode.ledger.rules;

import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;

public class CurrencyRule implements PaymentRule {

    @Override
    public void check(PaymentRequest request, Ledger ledger) {

        Account payer = ledger.getAccount(request.getPayerAccountId());
        Account payee = ledger.getAccount(request.getPayeeAccountId());

        String requestCurrency = request.getCurrency();
        String payerCurrency = payer.getCurrency();
        String payeeCurrency = payee.getCurrency();

        if (!requestCurrency.equals(payerCurrency) ||
                !requestCurrency.equals(payeeCurrency)) {

            throw new PaymentRejectedException(
                    "CURRENCY_MISMATCH",
                    "Account currencies do not match"
            );
        }
    }
}