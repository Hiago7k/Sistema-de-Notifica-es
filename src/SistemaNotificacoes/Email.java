package SistemaNotificacoes;

public class Email extends Comunicacao implements PushNotification {
    private String destino;
    private String assunto;

    public Email(String nome, String mensagem, String destino, String assunto) {
        super(nome, mensagem);
        this.destino = destino;
        this.assunto = assunto;
    }


    public String getDestino() {
        return destino;
    }

    public String getAssunto() {
        return assunto;
    }

    @Override
    public String toString() {
        return String.format("Meio %s | Assunto %s | Destino %s | Mensagem %s%n",
                this.getNome(),
                this.getAssunto(),
                this.getDestino(),
                this.getMensagem()
        );
    }

    @Override
    public void EnviarMensagem(Comunicacao comunicacao) {
        System.out.printf("Push %s%n", comunicacao.toString());
    }
}
