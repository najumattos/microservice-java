package com.mailflow.dispatcher.application.dto;

public record EmailDispatchResponse(
    String dispatchId,
    String executionId,
    DispatchStatus status // Estados do processamento
) {
    public enum DispatchStatus {
        ACCEPTED,
        PROCESSING,
        COMPLETED,
        SENT,
        FAILED
    }
}
