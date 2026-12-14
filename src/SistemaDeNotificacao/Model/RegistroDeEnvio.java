package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.ObservadorDeEnvio;

// Observer concreto: registra cada envio (auditoria).
public class RegistroDeEnvio implements ObservadorDeEnvio {
    @Override
    public void aoEnviar(String descricao) {
        System.out.println("  📋 [registro] " + descricao);
    }
}
