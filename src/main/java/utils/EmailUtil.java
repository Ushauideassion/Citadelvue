package utils;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.File;
import java.util.List;
import java.util.Properties;

public class EmailUtil {

    public static void sendFailureMail(Config config) throws Exception {

        if (!FailureCollector.hasFailures()) return;
        if (!config.sendEmail) return;

        Properties props = new Properties();
        props.put("mail.smtp.host", config.smtpHost);
        props.put("mail.smtp.port", config.smtpPort);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(config.fromEmail, config.password);
                    }
                });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(config.fromEmail));
        message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(config.failureToEmails));
        message.setSubject("❌ Automation Failure Report");

        Multipart multipart = new MimeMultipart();

        StringBuilder body = new StringBuilder("Failed Companies:\n\n");
        List<FailureCollector.Failure> failures = FailureCollector.getFailures();

        for (FailureCollector.Failure f : failures) {
            body.append(f.company).append(" - ").append(f.step).append("\n");

            MimeBodyPart attachment = new MimeBodyPart();
            attachment.attachFile(new File(f.screenshot));
            multipart.addBodyPart(attachment);
        }

        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText(body.toString());

        multipart.addBodyPart(textPart);
        message.setContent(multipart);

        Transport.send(message);
    }
    
}


