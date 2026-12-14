# Sistema de Notificações — Padrões de Projeto

Atividade de padrões de projeto em Java. Um único sistema de notificações
implementa quatro padrões trabalhando juntos: **Bridge, Composite, Command
e Observer**.

## Como rodar

Na raiz do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out SistemaDeNotificacao.Main
```

## Os padrões no sistema

### Bridge — tipo de notificação × canal de envio

A abstração (`Notificacao` e suas filhas `NotificacaoSimples`,
`NotificacaoUrgente` e `NotificacaoCobranca`) varia independente da
implementação (`CanalEnvio`: `EmailCanal`, `SmsCanal`, `WhatsAppCanal`).
Qualquer tipo de notificação combina com qualquer canal, sem criar uma
classe para cada combinação.

> Frase para explicar: "O Bridge separa o que é a notificação de como ela
> é enviada, então tipo e canal combinam livremente."

### Composite — pessoa e grupo tratados do mesmo jeito

`Pessoa` (folha) e `GrupoDeDestinatarios` (composto) implementam a mesma
interface `Destinatario`. Um grupo pode conter pessoas e outros grupos —
no `Main`, "Todos os clientes" contém o grupo "Clientes VIP" mais a Carla.
Quem envia chama `receber()` sem saber se é uma pessoa ou um grupo inteiro.

> Frase para explicar: "O Composite trata a parte e o todo da mesma forma:
> enviar para uma pessoa ou para um grupo é a mesma chamada."

### Command — cada envio é um objeto

`EnviarNotificacaoComando` encapsula um envio (notificação + destinatário)
como objeto, com `executar()` e `desfazer()`. A `CentralDeNotificacoes`
executa os comandos e guarda o histórico numa pilha, então o último envio
pode ser desfeito (no `Main`, o desfazer cancela a cobrança dos VIP).

> Frase para explicar: "O Command transforma o pedido de envio num objeto,
> e por isso dá para guardar histórico e desfazer, igual Ctrl+Z."

### Observer — interessados são avisados a cada envio

A `CentralDeNotificacoes` mantém uma lista de `ObservadorDeEnvio` e avisa
todos a cada envio executado. `RegistroDeEnvio` registra o que foi enviado
e `ContadorDeEnvios` conta os envios — nenhum dos dois é chamado
diretamente pelo código de envio.

> Frase para explicar: "No Observer, quem quer saber dos envios se cadastra
> e é avisado automaticamente, sem a central conhecer cada um deles."

## O que o `Main` demonstra

1. Bridge: três notificações de tipos diferentes por canais diferentes.
2. Composite: grupo dentro de grupo ("Todos os clientes" ⊃ "Clientes VIP").
3. Command + Observer: envio urgente para o grupo inteiro (3 pessoas) e
   cobrança só para os VIP (2 pessoas), com registro e contador avisados
   a cada envio.
4. Desfazer: o último comando é desfeito e o cancelamento é anunciado.
