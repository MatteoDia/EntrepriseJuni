package be.ehb.ngo.service;

import be.ehb.ngo.dto.ContactForm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;
    private final String fromAddress;
    private final String adminAddress;

    public MailService(JavaMailSender mailSender,
                       @Value("${app.mail.from}") String fromAddress,
                       @Value("${app.mail.admin}") String adminAddress) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
        this.adminAddress = adminAddress;
    }

    public void sendContactMessage(ContactForm form) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(adminAddress);
        message.setReplyTo(form.getEmail());
        message.setSubject("[Contact] " + form.getSubject());
        message.setText(
                "Nieuw bericht via de website\n\n" +
                "Naam: " + form.getName() + "\n" +
                "E-mail: " + form.getEmail() + "\n\n" +
                form.getMessage()
        );
        mailSender.send(message);
    }
}
