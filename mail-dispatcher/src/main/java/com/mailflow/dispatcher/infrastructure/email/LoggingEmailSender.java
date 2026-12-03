package com.mailflow.dispatcher.infrastructure.email;

import org.springframework.stereotype.Component;

import com.mailflow.dispatcher.application.port.outgoing.EmailSender;
import com.mailflow.dispatcher.domain.EmailMessage;

@Component
public class LoggingEmailSender implements EmailSender {

    @Override
    public void send(EmailMessage message) {
        System.out.println("Simulando envio de e-mail...");
        System.out.println("Destinatário: " + message.recipient());
        System.out.println("Assunto: " + message.subject());
        System.out.println("Conteúdo: " + message.htmlBody());
    }
}