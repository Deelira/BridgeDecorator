package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.Destinatario;
import java.util.ArrayList;
import java.util.List;

// Composite: guarda pessoas e outros grupos; receber() repassa
// para todos os filhos, sem quem envia precisar saber a diferenca.
public class GrupoDeDestinatarios implements Destinatario {
    private final String nome;
    private final List<Destinatario> membros = new ArrayList<>();

    public GrupoDeDestinatarios(String nome) {
        this.nome = nome;
    }

    public GrupoDeDestinatarios adicionar(Destinatario destinatario) {
        membros.add(destinatario);
        return this;
    }

    public void remover(Destinatario destinatario) {
        membros.remove(destinatario);
    }

    @Override
    public void receber(Notificacao notificacao) {
        for (Destinatario membro : membros) {
            membro.receber(notificacao);
        }
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int contarPessoas() {
        int total = 0;
        for (Destinatario membro : membros) {
            total += membro.contarPessoas();
        }
        return total;
    }
}
