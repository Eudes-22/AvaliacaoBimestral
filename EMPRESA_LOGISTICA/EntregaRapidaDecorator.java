public class EntregaRapidaDecorator extends TransporteDecorator {
    public EntregaRapidaDecorator(Transporte transporte) {
        super(transporte);
    }

    @Override
    public double calcularTarifa() {
        return super.calcularTarifa() * 1.5; // 50% a mais
    }
}

