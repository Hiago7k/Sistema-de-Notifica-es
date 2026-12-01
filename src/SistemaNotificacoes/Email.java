package SistemaNotificacoes;

public class Email extends Comunicacao{
    private String destino;
    private String assunto;

    public Email(String nome, String mensagem) {
        super(nome, mensagem);
    }

    public String getDestino() {
        return destino;
    }

    public String getAssunto() {
        return assunto;
    }
}
