package SOLID.SOLID_4e_DependencyInversion_Bad;

class PaymentService {
    private RazorpayPayment payment = new RazorpayPayment();
    public void pay() {
        payment.process();
    }
}