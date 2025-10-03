import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario usuario = new Usuario("Mariana", "mari@mail.com", "123.456.789-00");

        System.out.println("--- INFORMAÇÕES DA CORRIDA ---");

        System.out.print("Informe a coordenada X da origem: ");
        double xOrigem = sc.nextDouble();
        System.out.print("Informe a coordenada Y da origem: ");
        double yOrigem = sc.nextDouble();

        System.out.print("Informe a coordenada X do destino: ");
        double xDestino = sc.nextDouble();
        System.out.print("Informe a coordenada Y do destino: ");
        double yDestino = sc.nextDouble();
        sc.nextLine();

        Localizacao origem = new Localizacao(xOrigem, yOrigem);
        Localizacao destino = new Localizacao(xDestino, yDestino);
        double distancia = origem.calcularDistancia(destino);

        System.out.printf("\nDistância calculada: %.2f Km", distancia);

        Corrida corridaX = new CorridaX(origem, destino);
        Corrida corridaComfort = new CorridaComfort(origem, destino);
        Corrida corridaBlack = new CorridaBlack(origem, destino);
        Corrida corridaMoto = new CorridaMoto(origem, destino);

        System.out.println("\n--- TIPOS DE CORRIDA E VALORES TOTAIS ---");
        System.out.printf("1 - Corrida X: R$%.2f%n", corridaX.getValor());
        System.out.printf("2 - Corrida Comfort: R$%.2f%n", corridaComfort.getValor());
        System.out.printf("3 - Corrida Black: R$%.2f%n", corridaBlack.getValor());
        System.out.printf("4 - Corrida Moto: R$%.2f%n", corridaMoto.getValor());

        System.out.print("Escolha o tipo de corrida (1-4): ");
        int opcaoCorrida = sc.nextInt();
        sc.nextLine();

        Corrida corridaEscolhida;

        switch (opcaoCorrida) {
            case 1:
                corridaEscolhida = corridaX;
                break;
            case 2:
                corridaEscolhida = corridaComfort;
                break;
            case 3:
                corridaEscolhida = corridaBlack;
                break;
            case 4:
                corridaEscolhida = corridaMoto;
                break;
            default:
                System.out.println("Opção inválida. Usando Corrida X por padrão.");
                corridaEscolhida = corridaX;
        }

        double valorCorrida = corridaEscolhida.getValor();

        System.out.printf("\nCorrida %s confirmada. Valor total: R$%.2f%n",
                corridaEscolhida.getClass().getSimpleName(), valorCorrida);

        System.out.println("\n--- PAGAMENTO ---");
        System.out.println("Escolha a forma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão");
        System.out.println("3 - Dinheiro");
        System.out.print("Opção: ");

        int opcaoPagamento = sc.nextInt();
        sc.nextLine();

        Pagamento pagamento;
        float valorFloat = (float) valorCorrida;

        switch (opcaoPagamento) {
            case 1:
                pagamento = new Pix(valorFloat, "mariana.cpf@pix.com");
                break;
            case 2:
                pagamento = new Cartao(valorFloat, "1234567812345678");
                break;
            case 3:
                pagamento = new Dinheiro(valorFloat);
                break;
            default:
                System.out.println("Opção de pagamento inválida. Usando Dinheiro por padrão.");
                pagamento = new Dinheiro(valorFloat);
        }

        pagamento.processarPagamento();

        usuario.adicionarCorrida(corridaEscolhida);

        System.out.println("\n--- AVALIAÇÃO DO MOTORISTA ---");

        System.out.print("Sua nota (1 a 5): ");
        int nota = sc.nextInt();
        sc.nextLine();

        System.out.print("Comentário (opcional): ");
        String comentario = sc.nextLine();

        Avaliacao avaliacao = new Avaliacao(usuario.getNome(), nota, comentario);

        System.out.println("\n--- AVALIAÇÃO REGISTRADA ---");
        avaliacao.exibir();

        System.out.println("\n--- HISTÓRICO ---");
        usuario.listarHistorico();

    }
}