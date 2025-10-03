public class CorridaMoto extends Corrida {
    private static final double valorBase = 3.0; // Novo: Tarifa mínima
    private static final double valorKm = 1.0;

    public CorridaMoto(Localizacao origem, Localizacao destino) {
        super(origem, destino);
    }

    public double calcularValor() {
        double distancia = origem.calcularDistancia(destino);
        return valorBase + (distancia * valorKm);
    }
}