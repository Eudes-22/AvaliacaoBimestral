// Transporte Marítimo (baseado no volume)
public class TransporteMaritimo implements Transporte {
    private double volumeM3;
    private double valorPorM3 = 5.0; // exemplo

    public TransporteMaritimo(double volumeM3) {
        this.volumeM3 = volumeM3;
    }

    @Override
    public double calcularTarifa() {
        return volumeM3 * valorPorM3;
    }
}
