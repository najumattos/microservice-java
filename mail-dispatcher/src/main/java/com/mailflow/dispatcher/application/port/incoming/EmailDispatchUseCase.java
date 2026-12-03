package com.mailflow.dispatcher.application.port.incoming;

import com.mailflow.dispatcher.application.dto.EmailDispatchRequest;
import com.mailflow.dispatcher.application.dto.EmailDispatchResponse;

public interface EmailDispatchUseCase {
    public EmailDispatchResponse dispatch(EmailDispatchRequest request);
}
