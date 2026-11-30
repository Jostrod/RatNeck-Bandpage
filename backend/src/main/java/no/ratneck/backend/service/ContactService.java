package no.ratneck.backend.service;

import no.ratneck.backend.dto.ContactRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ContactService {


    private final JavaMailSender mailSender;
    @Value("${contact.mail.from}") private String mailFrom;
    @Value("${contact.mail.to}") private String mailTo;


    public ContactService(JavaMailSender mailSender){
        this.mailSender = mailSender;

    }


    public void sendContactEmail(ContactRequestDTO dto){

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(mailTo);
        mailMessage.setFrom(mailFrom);
        mailMessage.setText(dto.message());
        mailMessage.setReplyTo(dto.replyTo());
        mailMessage.setSubject("Mail from website");

        mailSender.send(mailMessage);

    }



}
