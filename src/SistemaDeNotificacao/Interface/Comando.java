package SistemaDeNotificacao.Interface;

// Command: o pedido de envio vira um objeto, com executar e desfazer.
public interface Comando {
    void executar();
    void desfazer();
    String getDescricao();
}
