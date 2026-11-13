package com.mailflow.dispatcher.domain;

public record EmailMessage(
    String recipient,
    String subject,
    String htmlBody
) {}
