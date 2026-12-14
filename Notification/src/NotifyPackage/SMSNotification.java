package NotifyPackage;

public class SMSNotification implements Notification {

    @Override
    public String sendNotification(String message) {
        return "SMS sent successfully: " + message;

    }
}