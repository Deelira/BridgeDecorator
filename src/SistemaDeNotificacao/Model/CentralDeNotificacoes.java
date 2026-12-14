package SistemaDeNotificacao.Model;

import SistemaDeNotificacao.Interface.Comando;
import SistemaDeNotificacao.Interface.ObservadorDeEnvio;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// Observer (Subject) + Command (Invoker): executa comandos de envio,
// guarda o historico para desfazer e avisa os observadores a cada envio.
public class CentralDeNotificacoes {
    private final List<ObservadorDeEnvio> observadores = new ArrayList<>();
    private final Deque<Comando> historico = new ArrayDeque<>();

    public void registrarObservador(ObservadorDeEnvio observador) {
        observadores.add(observador);
    }

    public void removerObservador(ObservadorDeEnvio observador) {
        observadores.remove(observador);
    }

    public void executar(Comando comando) {
        comando.executar();
        historico.push(comando);
        for (ObservadorDeEnvio observador : observadores) {
            observador.aoEnviar(comando.getDescricao());
        }
    }

    public void desfazerUltimo() {
        if (historico.isEmpty()) {
            System.out.println("Nada para desfazer.");
            return;
        }
        historico.pop().desfazer();
    }
}
