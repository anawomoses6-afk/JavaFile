package NotifyPackage;

public class NotificationCentre {

    public String send(Notification notification, String message) {
        return notification.sendNotification(message);
    }
}