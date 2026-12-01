package SistemaNotificacoes;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        int opcao = -1;
        String mensagem = "";

        Comunicacao comunicacao = new Comunicacao(null, null);

        do {
            System.out.println();
            System.out.printf("1 - Enviar notificação por e-mail%n");
            System.out.printf("2 - Enviar notificação por SMS%n");
            System.out.printf("3 - Listar notificações%n");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    // email
                    System.out.printf("Digite o assunto%n");
                    String assunto = teclado.nextLine();

                    System.out.printf("Digite a mensagem%n");
                    mensagem = teclado.nextLine();

                    System.out.printf("Digite o destino%n");
                    String destino = teclado.nextLine();

                    comunicacao = new Email("Email", mensagem, destino, assunto );
                    ComunicacaoService.enviarNotificao(comunicacao);

                    break;
                case 2:
                    // sms
                    break;
                case 3:
                    ComunicacaoService.listar();
                    break;
                default:
                    System.out.printf("Opção inválida%n");
                    break;
            }

        } while (opcao != 0);

    }
}
