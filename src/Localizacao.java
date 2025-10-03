public class Localizacao {
    private double x;
    private double y;

    public Localizacao(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double calcularDistancia(Localizacao destino) {
        double dx = destino.getX() - this.x;
        double dy = destino.getY() - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
