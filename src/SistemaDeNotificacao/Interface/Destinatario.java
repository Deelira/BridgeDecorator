package SistemaDeNotificacao.Interface;

import SistemaDeNotificacao.Model.Notificacao;

// Composite (Component): uma pessoa sozinha e um grupo inteiro
// sao tratados do mesmo jeito por quem envia.
public interface Destinatario {
    void receber(Notificacao notificacao);
    String getNome();
    int contarPessoas();
}
