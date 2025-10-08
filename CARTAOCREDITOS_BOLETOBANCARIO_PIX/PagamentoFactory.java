//Fábrica de Pagamentos
public class PagamentoFactory {
    public static Pagamento criarPagamento(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao":
                return new CartaoCreditoPagamento();
            case "boleto":
                return new BoletoPagamento();
            case "pix":
                return new PixPagamento();
            default:
                throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}

