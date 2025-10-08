// Decorador de Taxa Extra
public class TaxaExtraDecorator extends PagamentoDecorator {
    public TaxaExtraDecorator(Pagamento pagamento) {
        super(pagamento);
    }

    @Override
    public void processarPagamento(double valor) {
        double valorComTaxa = valor + 5.0; // taxa fixa
        System.out.println("Aplicando taxa extra de R$ 5,00");
        super.processarPagamento(valorComTaxa);
    }
}
