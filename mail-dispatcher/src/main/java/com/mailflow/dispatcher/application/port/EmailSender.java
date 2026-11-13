package com.mailflow.dispatcher.application.port;

import com.mailflow.dispatcher.domain.EmailMessage;

public interface EmailSender {

    void send(EmailMessage message);

}
