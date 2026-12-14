package NotifyPackage;

public class PushNotification implements Notification {

    @Override
    public String sendNotification(String message) {
        return "PUSH sent successfully: " + message;

    }
}
