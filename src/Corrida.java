public abstract class Corrida {
    protected Localizacao origem;
    protected Localizacao destino;
    protected double valor;

    public Corrida(Localizacao origem, Localizacao destino) {
        this.origem = origem;
        this.destino = destino;
        this.valor = calcularValor();
    }

    public abstract double calcularValor();

    public double getValor() {
        return valor;
    }
}