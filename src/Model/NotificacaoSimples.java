package Model;

import Interface.CanalEnvio;

public class NotificacaoSimples extends Notificacao{
    public NotificacaoSimples(CanalEnvio canal) {
        super(canal);
    }

    @Override
    protected String montarMensagem(String destinario) {
        return "Olá! Você tem uma nova mensagem.";
    }
}
