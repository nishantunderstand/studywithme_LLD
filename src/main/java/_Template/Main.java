package _Template;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Adapter DP
// Adapter
// Adaptee -> This we write to Adaptee the Code to work with that Adapter

// Target Inteface
interface PaymentGateWay{
    void pay(BigDecimal amount, PaymentStatus status,
             LocalDateTime currentTime);
}
enum PaymentStatus{
    SUCCESS, FAILED, IN_PROGRESS
}

// ------------------

// Adaptee || Shared By 3rd Part API
interface RazorPay3rdParty{
    void makePayment(double amount, String status, String timestamp);
}


class RazorPayAdaptor implements PaymentGateWay{
    private final RazorPay3rdParty razorPay3rdParty;

    public RazorPayAdaptor(RazorPay3rdParty razorPay3rdParty) {
        this.razorPay3rdParty = razorPay3rdParty;
    }

    @Override
    public void pay(BigDecimal amount, PaymentStatus status, LocalDateTime currentTime) {
        razorPay3rdParty.makePayment(
                    amount.doubleValue(),
                    status.name(),
                    currentTime.toString()
                    );
    }
}

public class Main {
}
