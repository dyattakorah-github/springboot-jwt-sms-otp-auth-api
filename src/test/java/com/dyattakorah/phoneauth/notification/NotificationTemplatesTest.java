package com.dyattakorah.phoneauth.notification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dyattakorah.phoneauth.notification.NotificationTemplates;

import javax.management.NotificationFilter;


public class NotificationTemplatesTest {
    @Test
    void verificationMessage() {
        String otp = "123456";

        String resultMessage = NotificationTemplates.verificationMessage(otp);

        assertEquals("Your verification code is 123457", resultMessage);
    }
}
