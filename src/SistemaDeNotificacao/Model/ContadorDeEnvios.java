package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.ObservadorDeEnvio;

// Observer concreto: conta quantos envios ja aconteceram.
public class ContadorDeEnvios implements ObservadorDeEnvio {
    private int total;

    @Override
    public void aoEnviar(String descricao) {
        total++;
        System.out.println("  🔢 [contador] total de envios: " + total);
    }
}
