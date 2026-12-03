package GOF.C_Behavioral_DP.GOF_21_StrategyDesignPattern.PaymentStrategy;

public class Client {
    public static void main(String[] args) {
        PaymentStrategy creditCard = new CreditCardPayment();
        PaymentContext paymenetContext = new PaymentContext(creditCard);
        paymenetContext.executePayment();
    }
}

/**
 * PaymentStrategy CreditCardPayment PaymentContext or PaymentProcessor Client
 * Code
 */
