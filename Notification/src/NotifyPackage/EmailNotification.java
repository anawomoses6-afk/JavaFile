package NotifyPackage;


public class EmailNotification implements Notification {

    @Override
    public String sendNotification(String message) {
        return "EMAIL sent successfully: " + message;


    }
}