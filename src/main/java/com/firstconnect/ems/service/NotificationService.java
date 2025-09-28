package com.firstconnect.ems.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void sendInvite(String email, String mobile, String tempCode) {
        // Stub: Integrate Email/SMS/WhatsApp providers here.
        String msg = "Invite sent to " + (email != null ? email : mobile) +
                " with link /api/onboarding/" + tempCode;
        log.info(msg);
    }
}
