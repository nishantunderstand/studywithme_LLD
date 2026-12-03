package GOF.C_Behavioral_DP.GOF_21_StrategyDesignPattern.PaymentStrategy;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("Credit Card Payment !!!");
    }
}
