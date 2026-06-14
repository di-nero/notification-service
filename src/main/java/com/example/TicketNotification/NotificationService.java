package com.example.TicketNotification;

import com.example.TicketNotification.DTO.TicketConfirmedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    private final JavaMailSender mailSender;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @RabbitListener(queues = "notification.queue")
    public void handleTicketConfirmed(TicketConfirmedEvent event) {
        log.info("Received ticket information: ticketId={} , event={} , email={}",
                event.getTicketId(), event.getEventName(), event.getUserEmail());
        sendEmail(event);
    }

    private void sendEmail(TicketConfirmedEvent event) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(event.getUserEmail());
        message.setSubject("Ticket Confirmed — " + event.getEventName());
        message.setText(
                "Hi,\n\n" +
                        "Your ticket #" + event.getTicketId() + " for " + event.getEventName() +
                        " has been confirmed on " + event.getConfirmedAt() + ".\n\n" +
                        "Thank you!"
        );

        mailSender.send(message);
        log.info("Email sent to {}", event.getUserEmail());
    }
}