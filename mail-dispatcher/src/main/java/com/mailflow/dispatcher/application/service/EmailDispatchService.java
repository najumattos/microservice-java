package com.mailflow.dispatcher.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.mailflow.dispatcher.application.dto.EmailDispatchRequest;
import com.mailflow.dispatcher.application.dto.EmailDispatchResponse;
import com.mailflow.dispatcher.application.port.incoming.EmailDispatchUseCase;
import com.mailflow.dispatcher.domain.DispatchStatus;

@Service
public class EmailDispatchService implements EmailDispatchUseCase {

    public EmailDispatchResponse dispatch(EmailDispatchRequest request) {
        String dispatchId = UUID.randomUUID().toString();

        return new EmailDispatchResponse(
            dispatchId,
            request.executionId(),
             DispatchStatus.ACCEPTED
        );
    }
}