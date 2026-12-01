package SistemaNotificacoes;

public class Comunicacao {
    private String nome;
    private String mensagem;

    public Comunicacao(String nome, String mensagem) {
        this.nome = nome;
        this.mensagem = mensagem;
    }

    public String getNome() {
        return nome;
    }

    public String getMensagem() {
        return mensagem;
    }

    @Override
    public String toString() {
        return String.format("Meio %s | Mensagem %s%n", this.getNome(), this.getMensagem());
    }
}
