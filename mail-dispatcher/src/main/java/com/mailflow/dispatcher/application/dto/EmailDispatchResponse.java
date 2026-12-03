package com.mailflow.dispatcher.application.dto;

import com.mailflow.dispatcher.domain.DispatchStatus;

public record EmailDispatchResponse(
    String dispatchId,
    String executionId,
    DispatchStatus status // Estados do processamento
) {  
}
