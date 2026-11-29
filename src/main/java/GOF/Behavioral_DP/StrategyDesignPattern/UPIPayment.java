package GOF.C_Behavioral_DP.GOF_2_StrategyDesignPattern;

public class UPIPayment implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("UPIPayment Payment !!!");
    }
}
