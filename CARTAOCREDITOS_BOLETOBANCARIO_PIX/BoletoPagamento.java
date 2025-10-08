// Pagamento com Boleto
public class BoletoPagamento implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Gerando Boleto Bancário no valor de R$ " + valor);
    }
}
