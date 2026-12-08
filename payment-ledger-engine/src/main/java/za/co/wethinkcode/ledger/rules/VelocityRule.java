package za.co.wethinkcode.ledger.rules;

import za.co.wethinkcode.ledger.exception.PaymentRejectedException;
import za.co.wethinkcode.ledger.ledger.Ledger;
import za.co.wethinkcode.ledger.payment.PaymentRequest;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VelocityRule implements PaymentRule {
    private final int maxPayments;
    private final Duration window;
    private final Map<String, List<Instant>> attempts = new HashMap<>();

    public VelocityRule(int maxPayments, Duration window) {
        if (maxPayments < 1) {
            throw new IllegalArgumentException("maxPayments must be at least 1");
        }
        this.maxPayments = maxPayments;
        this.window = window;
    }

    @Override
    public synchronized void check(PaymentRequest request, Ledger ledger) {
        // 1. get this payer's list (create an empty one if the payer is new)
        // 2. remove times older than (now minus window)
        // 3. count what is left
        // 4. record now
        // 5. if the count from step 3 was maxPayments or more, throw
        //    PaymentRejectedException("VELOCITY_EXCEEDED", ...)
    }
}