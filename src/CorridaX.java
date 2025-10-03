public class CorridaX extends Corrida {
    private static final double valorBase = 4.0; // Novo: Tarifa mínima
    private static final double valorKm = 1.5;

    public CorridaX(Localizacao origem, Localizacao destino) {
        super(origem, destino);
    }

    public double calcularValor() {
        double distancia = origem.calcularDistancia(destino);

        return valorBase + (distancia * valorKm);
    }
}