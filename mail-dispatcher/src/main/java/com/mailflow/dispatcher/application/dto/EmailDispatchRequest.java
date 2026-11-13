package com.mailflow.dispatcher.application.dto;

import java.util.List;

public record EmailDispatchRequest(
    String executionId, // Identifica uma execução específica da automação.
    String idempotencyKey, //	Evita processar duas vezes a mesma solicitação.
    String objectKey, // caminho do arquivo HTML no Blob Storage.
    String subject, //Assunto do e-mail.
    List<RecipientRequest> recipients // lista de destinatários.
) {
    //record aninhado (nested record): É um tipo declarado dentro de outro tipo.
    public record RecipientRequest(
        String recipientId,
        String email
    ) {}
}
