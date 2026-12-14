package NotifyPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmailNotificationTest {

    @Test
    void testThatEmailNotificationIsSentSuccessfully() {

        EmailNotification email = new EmailNotification();

        String result = email.sendNotification("Hello");

        assertEquals("EMAIL sent successfully: Hello", result);
    }
}