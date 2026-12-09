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

        List<Instant> times = attempts.computeIfAbsent(
                request.getPayerAccountId(), k -> new ArrayList<>());


        Instant now = Instant.now();
        Instant cutoff = now.minus(window);
        times.removeIf(time -> time.isBefore(cutoff));

        int count = times.size();
        times.add(now);

        if (count >= maxPayments) {
            throw new PaymentRejectedException(
                    "VELOCITY_EXCEEDED",
                    "Too many payment attempts"
            );
        }

    }
}