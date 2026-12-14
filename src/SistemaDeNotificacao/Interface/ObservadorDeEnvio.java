package SistemaDeNotificacao.Interface;

// Observer: quem quer ser avisado a cada envio implementa isto.
// A central nao conhece as classes concretas, so este contrato.
public interface ObservadorDeEnvio {
    void aoEnviar(String descricao);
}
