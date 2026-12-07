package za.co.wethinkcode.ledger.rules;

import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.account.CustomerAccount;
import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;

public class FundsRule implements PaymentRule {

    @Override
    public void check(PaymentRequest request, Ledger ledger) {

        // Retrieve the payer's account
        Account payer = ledger.getAccount(
                request.getPayerAccountId()
        );

        // Check whether the payer is a customer account
        if (!(payer instanceof CustomerAccount)) {
            throw new PaymentRejectedException(
                    "INVALID_ACCOUNT_TYPE",
                    "Payer must be a customer account"
            );
        }

        // Cast the payer to CustomerAccount
        CustomerAccount customer = (CustomerAccount) payer;

        // Retrieve the payment amount and available balance
        long amount = request.getAmountMinor();
        long availableBalance = customer.getAvailableMinor();

        // Check whether the customer has sufficient funds
        if (amount > availableBalance) {
            throw new PaymentRejectedException(
                    "INSUFFICIENT_FUNDS",
                    "Insufficient available balance"
            );
        }
    }
}