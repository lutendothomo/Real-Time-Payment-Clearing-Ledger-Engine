package za.co.wethinkcode.ledger.rules;


import za.co.wethinkcode.ledger.account.Account;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;
import za.co.wethinkcode.ledger.account.CustomerAccount;
import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
public class  LimitRule implements  PaymentRule{
    @Override
    public void check(PaymentRequest request, Ledger ledger) {
        Account payer = ledger.getAccount(
                request.getPayerAccountId());

        if (!(payer instanceof CustomerAccount)){
            return;
        }
        CustomerAccount customer = (CustomerAccount) payer;

        if (request.getAmountMinor()>customer.getPaymentLimitMinor()){
            throw new PaymentRejectedException("LIMIT_EXCEEDED","Amount exceeds the payment limit of account"+ customer.getAccountId());
        }


    }
}
