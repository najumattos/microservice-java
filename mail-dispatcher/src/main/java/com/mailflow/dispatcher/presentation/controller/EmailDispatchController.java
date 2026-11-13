package com.mailflow.dispatcher.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.mailflow.dispatcher.application.dto.EmailDispatchRequest;
import com.mailflow.dispatcher.application.service.EmailDispatchService;
import com.mailflow.dispatcher.domain.EmailMessage;

@RestController
@RequestMapping("/emails")
public class EmailDispatchController {
     private final EmailDispatchService emailDispatchService;

    public EmailDispatchController(EmailDispatchService emailDispatchService) {
        this.emailDispatchService = emailDispatchService;
    }
 @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public void dispatch(@RequestBody EmailDispatchRequest request) {

        EmailMessage message = new EmailMessage(
            request.recipient(),
            request.subject(),
            request.htmlBody()
        );

        emailDispatchService.dispatch(message);
    }
}
