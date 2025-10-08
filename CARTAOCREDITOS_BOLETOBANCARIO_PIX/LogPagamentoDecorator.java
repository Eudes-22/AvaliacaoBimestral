// Decorador de Log
public class LogPagamentoDecorator extends PagamentoDecorator {
    public LogPagamentoDecorator(Pagamento pagamento) {
        super(pagamento);
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("[LOG] Iniciando processamento...");
        super.processarPagamento(valor);
        System.out.println("[LOG] Pagamento concluído.");
    }
}


