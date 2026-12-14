package NotifyPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NotificationCentreTest {

    @Test
    void testThatSMSNotificationIsSentSuccessfully() {

        NotificationCentre centre = new NotificationCentre();
        Notification notification = new SMSNotification();

        String result = centre.send(notification, "Hello");

        assertEquals("SMS sent successfully: Hello", result);
    }

    @Test
    void testThatEmailNotificationIsSentSuccessfully() {

        NotificationCentre centre = new NotificationCentre();
        Notification notification = new EmailNotification();

        String result = centre.send(notification, "Hello");

        assertEquals("EMAIL sent successfully: Hello", result);
    }

    @Test
    void testThatPushNotificationIsSentSuccessfully() {

        NotificationCentre centre = new NotificationCentre();
        Notification notification = new PushNotification();

        String result = centre.send(notification, "Hello");

        assertEquals("PUSH sent successfully: Hello", result);
    }
}