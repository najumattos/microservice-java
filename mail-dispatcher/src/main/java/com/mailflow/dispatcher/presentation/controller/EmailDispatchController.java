package com.mailflow.dispatcher.presentation.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.mailflow.dispatcher.application.dto.EmailDispatchRequest;
import com.mailflow.dispatcher.application.dto.EmailDispatchResponse;
import com.mailflow.dispatcher.application.service.EmailDispatchService;


@RestController
@RequestMapping("/api/v1/dispatches")
public class EmailDispatchController {
    private final EmailDispatchService emailDispatchService;

    public EmailDispatchController(EmailDispatchService emailDispatchService) {
        this.emailDispatchService = emailDispatchService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public EmailDispatchResponse Dispatch(@RequestBody EmailDispatchRequest request) {
        return emailDispatchService.Dispatch(request);
    }
}
