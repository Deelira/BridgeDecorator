package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.Comando;
import SistemaDeNotificacao.Interface.Destinatario;

// Command concreto: guarda notificacao + destinatario (pessoa ou grupo)
// e sabe "desfazer" avisando o cancelamento pelo mesmo canal.
public class EnviarNotificacaoComando implements Comando {
    private final Notificacao notificacao;
    private final Destinatario destinatario;

    public EnviarNotificacaoComando(Notificacao notificacao, Destinatario destinatario) {
        this.notificacao = notificacao;
        this.destinatario = destinatario;
    }

    @Override
    public void executar() {
        destinatario.receber(notificacao);
    }

    @Override
    public void desfazer() {
        System.out.println("↩️ Envio cancelado para " + destinatario.getNome()
                + " (" + destinatario.contarPessoas() + " pessoa(s) avisadas do cancelamento)");
    }

    @Override
    public String getDescricao() {
        return notificacao.getClass().getSimpleName() + " -> " + destinatario.getNome()
                + " (" + destinatario.contarPessoas() + " pessoa(s)) via " + notificacao.getCanalNome();
    }
}
