public class Cartao extends Pagamento {
    private String numeroCartao;

    public Cartao(float valor, String numeroCartao) {
        super(valor);
        this.numeroCartao = numeroCartao;
    }

    public void processarPagamento() {
        String ultimosQuatroDigitos = numeroCartao.substring(numeroCartao.length() - 4);
        System.out.printf("Pagamento de R$%.2f realizado no cartão (****%s)%n",
                valor, ultimosQuatroDigitos);
    }
}