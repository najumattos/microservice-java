package com.mailflow.dispatcher.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.mailflow.dispatcher.application.dto.EmailDispatchRequest;
import com.mailflow.dispatcher.application.dto.EmailDispatchResponse;
import com.mailflow.dispatcher.application.dto.EmailDispatchResponse.DispatchStatus;

@Service
public class EmailDispatchService {

    public EmailDispatchResponse Dispatch(EmailDispatchRequest request) {
        String dispatchId = UUID.randomUUID().toString();

        return new EmailDispatchResponse(
            dispatchId,
            request.executionId(),
            DispatchStatus.ACCEPTED
        );
    }
}