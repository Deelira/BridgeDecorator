package SistemaDeNotificacao;

import SistemaDeNotificacao.Interface.Comando;
import SistemaDeNotificacao.Model.CentralDeNotificacoes;
import SistemaDeNotificacao.Model.ContadorDeEnvios;
import SistemaDeNotificacao.Model.EmailCanal;
import SistemaDeNotificacao.Model.EnviarNotificacaoComando;
import SistemaDeNotificacao.Model.GrupoDeDestinatarios;
import SistemaDeNotificacao.Model.Notificacao;
import SistemaDeNotificacao.Model.NotificacaoCobranca;
import SistemaDeNotificacao.Model.NotificacaoSimples;
import SistemaDeNotificacao.Model.NotificacaoUrgente;
import SistemaDeNotificacao.Model.Pessoa;
import SistemaDeNotificacao.Model.RegistroDeEnvio;
import SistemaDeNotificacao.Model.SmsCanal;
import SistemaDeNotificacao.Model.WhatsAppCanal;

// Um sistema so, varios padroes trabalhando juntos:
// Bridge    -> tipo de notificacao x canal de envio (combinacao livre)
// Composite -> pessoa e grupo de destinatarios tratados do mesmo jeito
// Command   -> cada envio e um objeto, com historico e desfazer
// Observer  -> registro e contador sao avisados a cada envio
public class Main {
    public static void main(String[] args) {

        // Bridge: notificacao e canal variam de forma independente
        Notificacao n1 = new NotificacaoUrgente(new WhatsAppCanal());
        Notificacao n2 = new NotificacaoCobranca(new EmailCanal(), 249.90);
        Notificacao n3 = new NotificacaoSimples(new SmsCanal());

        n1.notificar("+55 83 9999-9999");
        n2.notificar("cliente@email.com");
        n3.notificar("+55 88 9999-9999");

        // Composite: grupo dentro de grupo
        GrupoDeDestinatarios clientesVip = new GrupoDeDestinatarios("Clientes VIP")
                .adicionar(new Pessoa("Ana", "+55 83 91111-1111"))
                .adicionar(new Pessoa("Bruno", "+55 83 92222-2222"));

        GrupoDeDestinatarios todosOsClientes = new GrupoDeDestinatarios("Todos os clientes")
                .adicionar(clientesVip)
                .adicionar(new Pessoa("Carla", "+55 83 93333-3333"));

        // Observer: quem quer ser avisado a cada envio
        CentralDeNotificacoes central = new CentralDeNotificacoes();
        central.registrarObservador(new RegistroDeEnvio());
        central.registrarObservador(new ContadorDeEnvios());

        // Command: envio como objeto, executado pela central
        System.out.println("\n== Envio urgente para o grupo inteiro ==");
        Comando urgenteParaTodos = new EnviarNotificacaoComando(
                new NotificacaoUrgente(new WhatsAppCanal()), todosOsClientes);
        central.executar(urgenteParaTodos);

        System.out.println("\n== Cobranca so para os VIP ==");
        central.executar(new EnviarNotificacaoComando(
                new NotificacaoCobranca(new EmailCanal(), 99.90), clientesVip));

        System.out.println("\n== Desfazendo o ultimo envio ==");
        central.desfazerUltimo();
    }
}
