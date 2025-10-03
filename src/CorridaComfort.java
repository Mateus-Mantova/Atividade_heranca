public class CorridaComfort extends Corrida {
    private static final double valorBase = 6.0; // Novo: Tarifa mínima
    private static final double valorKm = 2.5;

    public CorridaComfort(Localizacao origem, Localizacao destino) {
        super(origem, destino);
    }

    public double calcularValor() {
        double distancia = origem.calcularDistancia(destino);
        return valorBase + (distancia * valorKm);
    }
}