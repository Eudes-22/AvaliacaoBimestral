// Transporte Terrestre (baseado na distância em km)
public class TransporteTerrestre implements Transporte {
    private double distanciaKm;
    private double valorPorKm = 2.0; // exemplo

    public TransporteTerrestre(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public double calcularTarifa() {
        return distanciaKm * valorPorKm;
    }
}

