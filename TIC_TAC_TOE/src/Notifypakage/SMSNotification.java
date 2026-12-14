package NotifyPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SMSNotificationTest {

    @Test
    void testThatSMSNotificationIsSentSuccessfully() {

        SMSNotification sms = new SMSNotification();

        String result = sms.sendNotification("Hello");

        assertEquals("SMS sent successfully: Hello", result);
    }
}