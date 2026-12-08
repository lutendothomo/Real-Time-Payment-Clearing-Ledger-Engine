package za.co.wethinkcode.ledger.rules;


import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;
import za.co.wethinkcode.ledger.account.CustomerAccount;
import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
public class  LimitRule{
    public void check(PaymentRequest request, Ledger ledger) {
        Account payer = ledger.getAccount(
                request.getPayerAccountId());
    }
}
