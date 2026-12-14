package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.Destinatario;

// Composite (Leaf): o destinatario simples, sem filhos.
public class Pessoa implements Destinatario {
    private final String nome;
    private final String contato;

    public Pessoa(String nome, String contato) {
        this.nome = nome;
        this.contato = contato;
    }

    @Override
    public void receber(Notificacao notificacao) {
        notificacao.notificar(contato);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int contarPessoas() {
        return 1;
    }
}
