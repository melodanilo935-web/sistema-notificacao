# Sistema de Notificação

Projeto prático de Análise e Projeto de Sistemas I que modela o envio de notificações pelos canais **Gmail**, **SMS** e **Push**.

## Padrões de Projeto Utilizados

* **Factory Method (`NotificacaoFactory`):** centraliza a criação das instâncias de notificação (`NotificacaoGmail`, `NotificacaoSMS` e `NotificacaoPush`) a partir do canal pedido, evitando vários blocos condicionais no código cliente.
* **Strategy (`EnvioStrategy`):** encapsula e permite alternar a estratégia de envio em tempo de execução por meio da interface comum `Notificacao`.

## Repositório

* Link: `https://github.com/melodanilo935-web/sistema-notificacao`
