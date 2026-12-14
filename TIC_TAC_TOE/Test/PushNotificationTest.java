package NotifyPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PushNotificationTest {

    @Test
    void testThatPushNotificationIsSentSuccessfully() {

        PushNotification push = new PushNotification();

        String result = push.sendNotification("Hello");

        assertEquals("PUSH sent successfully: Hello", result);
    }
}