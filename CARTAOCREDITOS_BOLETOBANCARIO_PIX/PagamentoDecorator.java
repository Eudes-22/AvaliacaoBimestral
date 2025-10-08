//Decorator genérico
public abstract class PagamentoDecorator implements Pagamento {
    protected Pagamento pagamento;

    public PagamentoDecorator(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    @Override
    public void processarPagamento(double valor) {
        pagamento.processarPagamento(valor);
    }
}

