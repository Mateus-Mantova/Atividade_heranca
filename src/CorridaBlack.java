public class CorridaBlack extends Corrida {
    private static final double valorBase = 8.0; // Novo: Tarifa mínima
    private static final double valorKm = 4.0;

    public CorridaBlack(Localizacao origem, Localizacao destino) {
        super(origem, destino);
    }

    public double calcularValor() {
        double distancia = origem.calcularDistancia(destino);
        return valorBase + (distancia * valorKm);
    }
}