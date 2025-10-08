public class Main {
    public static void main(String[] args) {
        // Configuração dinâmica (ex: usuário escolheu "pix")
        Pagamento pagamento = PagamentoFactory.criarPagamento("pix");

        // Adicionando decoradores dinamicamente
        pagamento = new LogPagamentoDecorator(pagamento);
        pagamento = new TaxaExtraDecorator(pagamento);

        // Processar pagamento
        pagamento.processarPagamento(100.0);
    }
}

