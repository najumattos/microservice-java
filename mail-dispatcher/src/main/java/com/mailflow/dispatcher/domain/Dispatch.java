package com.mailflow.dispatcher.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Dispatch {

    private final String id;
    private final String executionId;
    private final String idempotencyKey;
    private final String objectKey;
    private final String subject;
    private DispatchStatus status;
    private final LocalDateTime createdAt;
    private final List<RecipientDelivery> deliveries;

    public Dispatch(
        String executionId,
        String idempotencyKey,
        String objectKey,
        String subject
    ) { this.id = UUID.randomUUID().toString();
        this.executionId = executionId;
        this.idempotencyKey = idempotencyKey;
        this.objectKey = objectKey;
        this.subject = subject;
        this.status = DispatchStatus.ACCEPTED;
        this.createdAt = LocalDateTime.now();
        this.deliveries = new ArrayList<>();
    }
public void addDelivery(RecipientDelivery delivery) {
    if (status != DispatchStatus.ACCEPTED) {
        throw new IllegalStateException(
            "Não é possível adicionar entregas após o início do processamento."
        );
    }

    this.deliveries.add(delivery);
}
public List<RecipientDelivery> getDeliveries() {
    return List.copyOf(deliveries);
}
    public String getId() {
        return id;
    }

    public String getExecutionId() {
        return executionId;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getObjectKey() {
        return objectKey;
    }

    public String getSubject() {
        return subject;
    }

    public DispatchStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void startProcessing() {
        if (status != DispatchStatus.ACCEPTED) {
            throw new IllegalStateException(
                "Somente solicitações de envio com status ACCEPTED podem iniciar o processamento."
            );
        }

        status = DispatchStatus.PROCESSING;
    }

    public void complete() {
        if (status != DispatchStatus.PROCESSING) {
            throw new IllegalStateException(
                "Somente solicitações de envio que estejam em processamento podem ser concluídas."
            );
        }

        status = DispatchStatus.COMPLETED;
    }

    public void fail() {
        if (status != DispatchStatus.PROCESSING) {
            throw new IllegalStateException(
                "Somente solicitações de envio que estejam em processamento podem falhar."
            );
        }

        status = DispatchStatus.FAILED;
    }
}