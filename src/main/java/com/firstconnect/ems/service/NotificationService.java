package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.repo.InviteRepository;
import com.sendgrid.*;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    @Value("${app.form.base-url}")
    private String formBaseUrl;

    @Value("${sendgrid.api-key}")
    private String sendGridApiKey;

    @Value("${sendgrid.from-email}")
    private String fromEmail;
    
    private final InviteRepository inviteRepository;

    public NotificationService(InviteRepository inviteRepository) {
        this.inviteRepository = inviteRepository;
    }

    public void sendInvite(Invite invite) {
        String link = formBaseUrl + "?tempCode=" + invite.getTempCode();
        String subject = "Complete your onboarding - FirstConnect";
        String content = "Hi " + invite.getName() + ",\n\n"
                + "Please complete your onboarding by filling out the form at this link:\n"
                + link + "\n\n"
                + "Thanks,\nFirstConnect HR Team";

        try {
            sendEmail(invite.getEmail(), subject, content);
            log.info("✅ Email sent to {} ({}) with onboarding link", invite.getName(), invite.getEmail());
            invite.setStatus(InviteStatus.SENT);
            inviteRepository.save(invite);
        } catch (IOException e) {
            log.error("❌ Failed to send email to {}: {}", invite.getEmail(), e.getMessage());
        }
    }

    private void sendEmail(String toEmail, String subject, String body) throws IOException {
        Email from = new Email(fromEmail);
        Email to = new Email(toEmail);
        Content content = new Content("text/plain", body);
        Mail mail = new Mail(from, subject, to, content);

        SendGrid sg = new SendGrid(sendGridApiKey);
        Request request = new Request();
        request.setMethod(Method.POST);
        request.setEndpoint("mail/send");
        request.setBody(mail.build());

        sg.api(request);
    }
}
