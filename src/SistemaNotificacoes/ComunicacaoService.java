package SistemaNotificacoes;

import java.util.LinkedList;

public class ComunicacaoService {
    private static LinkedList<Comunicacao> comunicacoes = new LinkedList<>();

    public static void enviarNotificao(Comunicacao comunicacao) {
        System.out.printf("Enviando notificação%n");
        System.out.printf("Enviado através %s%n", comunicacao.toString());
        comunicacoes.add(comunicacao);
    }

    public static void listar() {
        if (comunicacoes.isEmpty()) {
            System.out.printf("Vazio%n");
            return;
        }

        for (Comunicacao c : comunicacoes) {
            System.out.printf("%s", c.toString());
        }
    }
}
