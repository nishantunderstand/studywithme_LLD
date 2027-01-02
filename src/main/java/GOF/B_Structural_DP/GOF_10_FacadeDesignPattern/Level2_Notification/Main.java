package GOF.B_Structural_DP.GOF_10_FacadeDesignPattern.Level2_Notification;

class EmailService{
    void sendEmail(String to, String msg){
        System.out.println("Email To "+to + ": "+ msg);
    }
}
class SmsService{
    void sendSms(String phone, String msg){
        System.out.println("SMS To "+phone + ": "+ msg);
    }
}
class PushService{
    void sendPush(String deviceId, String msg){
        System.out.println("Push To "+deviceId + ": "+ msg);
    }
}

record User(String email,String phone, String deviceId){}

// Facade
class NotificationFacade{
    private final EmailService emailService;
    private final SmsService smsService;
    private final PushService pushService;

    public NotificationFacade(EmailService emailService, SmsService smsService, PushService pushService) {
        this.emailService = emailService;
        this.smsService = smsService;
        this.pushService = pushService;
    }

    void orderShipped(User user, String orderId){
        String msg = "Order " + orderId + "has Shipped";
        emailService.sendEmail(user.email(), msg);
        smsService.sendSms(user.phone(),msg);
        pushService.sendPush(user.deviceId(), msg);
    }
}

public class Main {
    public static void main(String[] args) {
        NotificationFacade notificationFacade = new NotificationFacade(
          new EmailService(), new SmsService(),new PushService()
        );
        User user = new User("Amankumar@gmail.com","+911919199191","Redmi-12");
        notificationFacade.orderShipped(user,"ORD-11");
    }
}
