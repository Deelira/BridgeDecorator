package Model;

import Interface.CanalEnvio;

public class NotificacaoUrgente extends Notificacao{
    public NotificacaoUrgente(CanalEnvio canal) {
        super(canal);
    }

    @Override
    protected String montarMensagem(String destinario) {
        return "Urgente: Ação necessária imediatamente!";
    }
}
