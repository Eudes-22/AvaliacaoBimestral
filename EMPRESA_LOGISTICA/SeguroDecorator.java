// Seguro
public class SeguroDecorator extends TransporteDecorator {
    public SeguroDecorator(Transporte transporte) {
        super(transporte);
    }

    @Override
    public double calcularTarifa() {
        return super.calcularTarifa() + 50.0; // taxa fixa de seguro
    }
}


