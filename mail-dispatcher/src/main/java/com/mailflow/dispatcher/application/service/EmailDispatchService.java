package com.mailflow.dispatcher.application.service;

import org.springframework.stereotype.Service;

import com.mailflow.dispatcher.application.port.EmailSender;
import com.mailflow.dispatcher.domain.EmailMessage;

@Service
public class EmailDispatchService {

    private final EmailSender emailSender;

    public EmailDispatchService(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void dispatch(EmailMessage message) {
        emailSender.send(message);
    }
}