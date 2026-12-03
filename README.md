# Mail Flow

Projeto de estudo de uma solução para gerar e despachar e-mails personalizados. O repositório contém dois serviços Spring Boot independentes: `mail-generator` e `mail-dispatcher`.

> **Status:** estrutura inicial em desenvolvimento.

## Tecnologias

- Java 21
- Spring Boot 4.1.2
- Maven Wrapper em cada serviço
- Spring MVC e Bean Validation no Dispatcher
- Thymeleaf e Spring MVC no Generator
- Azure Blob Storage e Azure Communication Services Email como integrações planejadas

## API do Dispatcher

### Solicitar um envio

```http
POST http://localhost:8080/api/v1/dispatches
Content-Type: application/json

{
  "executionId": "exec-123",
  "idempotencyKey": "exec-123",
  "objectKey": "relationship-anniversary/automation-45/month-01.html",
  "subject": "Nosso primeiro mês",
  "recipients": [
    {
      "recipientId": "recipient-1",
      "email": "pessoa1@example.com"
    },
    {
      "recipientId": "recipient-2",
      "email": "pessoa2@example.com"
    }
  ]
}
```

Resposta atual (`202 Accepted`):

```json
{
  "dispatchId": "<uuid gerado>",
  "executionId": "exec-123",
  "status": "ACCEPTED"
}
```

## Estados de processamento

O domínio do Dispatcher define os estados da solicitação:

| Estado | Significado |
| --- | --- |
| `ACCEPTED` | Solicitação recebida. |
| `PROCESSING` | Processamento em andamento. |
| `COMPLETED` | Processamento finalizado, mesmo que alguma entrega individual tenha falhado. |
| `FAILED` | Solicitação de processamento falhou. |

Para cada destinatário, o domínio define `PENDING`, `SENT` e `FAILED`. Esses estados estão modelados.

## Estrutura do repositório

```text
mail-dispatcher/   API de solicitação de envio e domínio de despacho
mail-generator/    Serviço planejado para gerar e agendar e-mails
```

Cada pasta possui seu próprio `pom.xml`, wrapper Maven, configuração `application.yaml` e classe de inicialização.

