package GOF.B_Structural_DP.GOF_6_AdapterDesignPattern.Level1;

/**
 * Adapter DP
 *
 * PaymentProcessor : Interface
 * RazorPayService : Adaptee | ThirdPartyService
 * RazorPayAdapter : Adapter
 * Main :
 *
 */


/**
 *         PaymentProcessor
 *              (Target)
 *                 |
 *                 |
 *          PaymentAdapter
 *              (Adapter)
 *                 |
 *                 |
 *         ThirdPartyPayment
 *              (Adaptee)
 */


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



public class Main {
}
