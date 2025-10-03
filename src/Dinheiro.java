public class Dinheiro extends Pagamento {
    public Dinheiro(float valor) {
        super(valor);
    }

    public void processarPagamento() {
        System.out.printf("Pagamento de R$%.2f realizado em dinheiro.%n", valor);
    }
}