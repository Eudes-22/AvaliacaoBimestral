public abstract class TransporteDecorator implements Transporte {
    protected Transporte transporte;

    public TransporteDecorator(Transporte transporte) {
        this.transporte = transporte;
    }

    @Override
    public double calcularTarifa() {
        return transporte.calcularTarifa();
    }
}
