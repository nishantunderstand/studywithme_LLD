package GOF.Structural_DP.GOF_6_AdapterDesignPattern.Level2;

/**
 * Adapter DP
 *
 * PaymentProcessor : Interface
 * RazorPayService : Adaptee | ThirdPartyService
 * RazorPayAdapter : Adapter
 * Main :
 *
 */

import SOLID.SOLID_4b_OpenClosed_Good.Payment;

/**
 *                  PaymentProcessor (Target)
 *                            |
 *              +-------------+-------------+
 *              |             |             |
 *        RazorPayAdapter  PayPalAdapter  StripeAdapter
 *              |             |             |
 *              v             v             v
 *        RazorPayService  PayPalService  StripeService
 *           (Adaptee)       (Adaptee)      (Adaptee)
 */

class RazorPayService{
    public void makeRazorPayment(double amount) {
        System.out.println("RazorPay: " + amount);
    }
}


class PaypalPayService{
    public void makePaypalPayment(double amount) {
        System.out.println("Paypal: " + amount);
    }
}


class StripePayService{
    public void makeStripePayment(double amount) {
        System.out.println("Stripe: " + amount);
    }
}

interface PaymentProcessor{
    void pay(double amount);
}

class RazorPayAdaptor implements PaymentProcessor {
    private final RazorPayService razorPayService;
    public RazorPayAdaptor(RazorPayService service) {
        this.razorPayService  = service;
    }
    @Override
    public void pay(double amount) {
        razorPayService.makeRazorPayment(amount);
    }
}

// PaypalPayService
class PaypalAdaptor implements PaymentProcessor{
    private final PaypalPayService paypalPayService;

    public PaypalAdaptor(PaypalPayService paypalPayService) {
        this.paypalPayService = paypalPayService;
    }
    @Override
    public void pay(double amount) {
        paypalPayService.makePaypalPayment(amount);
    }
}

// StripePayService
class StripeAdaptor implements PaymentProcessor{
    private final StripePayService stripePayService;
    public StripeAdaptor(StripePayService stripePayService) {
        this.stripePayService = stripePayService;
    }
    @Override
    public void pay(double amount) {
        stripePayService.makeStripePayment(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentProcessor razorPay = new RazorPayAdaptor(new RazorPayService());
        PaymentProcessor payPalPay = new PaypalAdaptor(new PaypalPayService());
        PaymentProcessor stripePay = new StripeAdaptor(new StripePayService());

        razorPay.pay(1000);
        payPalPay.pay(1000);
        stripePay.pay(1000);
    }
}
