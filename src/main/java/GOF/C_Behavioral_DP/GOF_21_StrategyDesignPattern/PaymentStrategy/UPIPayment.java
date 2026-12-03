package GOF.C_Behavioral_DP.GOF_21_StrategyDesignPattern.PaymentStrategy;

public class UPIPayment implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("UPIPayment Payment !!!");
    }
}
