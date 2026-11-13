# microservice-java

1. O Mail Generator gera o arquivo HTML personalizado.
2. O arquivo é armazenado em um bucket na nuvem.
3. Quando chegar a data programada, o Mail Dispatcher recupera o HTML do bucket.
4. O Dispatcher envia o conteúdo utilizando um serviço de entrega de e-mails.
5. O resultado do envio é registrado no histórico.

## Techs

- Azure Blob Storage: armazenar os arquivos HTML gerados pelo Mail Generator.
- Azure Communication Services Email (ACS Email): realizar o envio.
- Mail Dispatcher: buscar o HTML no Blob Storage e enviá-lo pelo ACS.
- Mail Generator: controlar as automações, gerar o HTML, armazená-lo e solicitar o envio ao Dispatcher.

## Implementação

1. Definir os contratos entre Generator e Dispatcher.
2. Criar as interfaces de armazenamento e envio.
3. Implementar e testar o armazenamento localmente, sem depender da Azure.
4. Substituir a implementação local pelo Azure Blob Storage.
5. Integrar o ACS Email.
6. Testar o fluxo completo.

## **Estados do processamento**



| Estado         | Significado                                     |
| -------------- | ----------------------------------------------- |
| `ACCEPTED`   | Solicitação recebida pelo Dispatcher.         |
| `PROCESSING` | HTML sendo recuperado e e-mails sendo enviados. |
| `COMPLETED`  | Todos os destinatários foram processados.      |
| `SENT`       | E-mail enviado para aquele destinatário.       |
| `FAILED`     | Falha no envio para aquele destinatário.       |

`COMPLETED` não significa necessariamente que todos foram enviados com sucesso. Significa que o processamento terminou.


## 

Inicie o Mail Dispatcher com `<span>mvnw.cmd spring-boot:run</span>`
