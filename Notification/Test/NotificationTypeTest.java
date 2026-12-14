package NotifyPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class NotificationTypeTest {

        @Test
        void testThatSMSTypeCreatesSMSNotification() {
            Notification notification = NotificationType.SMS.createNotification();

            assertInstanceOf(SMSNotification.class, notification);
        }

        @Test
        void testThatEmailTypeCreatesEmailNotification() {
            Notification notification = NotificationType.EMAIL.createNotification();

            assertInstanceOf(EmailNotification.class, notification);
        }

        @Test
        void testThatPushTypeCreatesPushNotification() {
            Notification notification = NotificationType.PUSH.createNotification();

            assertInstanceOf(PushNotification.class, notification);
        }
    }

