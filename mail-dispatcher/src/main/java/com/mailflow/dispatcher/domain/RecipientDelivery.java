package com.mailflow.dispatcher.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class RecipientDelivery {

    private final String id;
    private final String recipientId;
    private final String email;
    private RecipientDeliveryStatus status;
    private String errorCode;
    private final LocalDateTime createdAt;

    public RecipientDelivery(
        String recipientId,
        String email
    ) {
        this.id = UUID.randomUUID().toString();
        this.recipientId = recipientId;
        this.email = email;
        this.status = RecipientDeliveryStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }
  public void markAsSent() {
    if (status != RecipientDeliveryStatus.PENDING) {
        throw new IllegalStateException(
            "Somente solicitações pendentes podem ser marcadas como enviadas."
        );
    }

    status = RecipientDeliveryStatus.SENT;
}

public void markAsFailed(String errorCode) {
    if (status != RecipientDeliveryStatus.PENDING) {
        throw new IllegalStateException(
            "Somente solicitações de envio que estejam em processamento podem falhar."
        );
    }

    this.status = RecipientDeliveryStatus.FAILED;
    this.errorCode = errorCode;
}

public String getId() {
    return id;
}

public String getRecipientId() {
    return recipientId;
}

public String getEmail() {
    return email;
}

public RecipientDeliveryStatus getStatus() {
    return status;
}

public String getErrorCode() {
    return errorCode;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}
}
