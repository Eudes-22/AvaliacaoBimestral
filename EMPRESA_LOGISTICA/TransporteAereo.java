// Transporte Aéreo (baseado no peso da carga)
public class TransporteAereo implements Transporte {
    private double pesoKg;
    private double valorPorKg = 10.0; // exemplo

    public TransporteAereo(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    @Override
    public double calcularTarifa() {
        return pesoKg * valorPorKg;
    }
}

