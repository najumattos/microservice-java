package com.mailflow.dispatcher.application.dto;

public record EmailDispatchRequest(
    String recipient,
    String subject,
    String htmlBody
) {}
