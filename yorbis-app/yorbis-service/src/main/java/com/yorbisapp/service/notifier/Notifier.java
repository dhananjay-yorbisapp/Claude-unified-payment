package com.yorbisapp.service.notifier;

import org.springframework.stereotype.Component;

@Component
public class Notifier {
    public void notifyUser(String toIdentifier, String subject, String body) {
        // Replace with real email/push integration (SES/SendGrid/SMS)
        System.out.printf("[Notifier] to=%s subject=%s body=%s%n", toIdentifier, subject, body);
    }
}
