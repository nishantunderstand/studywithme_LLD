package SOLID.SOLID_4b_OpenClosed_Good;

/**
 * Created : 2026-08-15 12:55:29
 */
public class UPIPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("UPI Payment.....");
    }
}
