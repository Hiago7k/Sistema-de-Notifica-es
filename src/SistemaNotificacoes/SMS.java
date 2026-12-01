package SistemaNotificacoes;

public class SMS extends Comunicacao  implements PushNotification{
    private String numeroTelefone;

    public SMS(String nome, String mensagem, String numeroTelefone) {
        super(nome, mensagem);
        this.numeroTelefone = numeroTelefone;
    }

    public String getNumeroTelefone() {
        return numeroTelefone;
    }


    @Override
    public String toString() {
        return String.format("Meio %s | Telefone %s | Mensagem %s%n",
                this.getNome(),
                this.getNumeroTelefone(),
                this.getMensagem()
        );
    }

    @Override
    public void EnviarMensagem(Comunicacao comunicacao) {
        System.out.printf("Push %s%n", comunicacao.toString());
    }
}
