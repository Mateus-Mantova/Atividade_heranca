public class Pix extends Pagamento {
    private String chavePix;

    public Pix(float valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public void processarPagamento() {
        System.out.printf("Pagamento de R$%.2f realizado via PIX (chave: %s)%n", valor, chavePix);
    }
}