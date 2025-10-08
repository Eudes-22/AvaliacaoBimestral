// Pagamento com PIX
public class PixPagamento implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento via PIX: R$ " + valor);
    }
}
