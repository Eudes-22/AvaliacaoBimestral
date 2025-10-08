public class Relatorio implements Documento {
    private String cor;
    private String fonte;
    private String logotipo;

    public Relatorio(String cor, String fonte, String logotipo) {
        this.cor = cor;
        this.fonte = fonte;
        this.logotipo = logotipo;
    }

    @Override
    public Documento clonar() {
        return new Relatorio(this.cor, this.fonte, this.logotipo);
    }

    @Override
    public void exibir() {
        System.out.println("Relatório [Cor: " + cor + ", Fonte: " + fonte + ", Logotipo: " + logotipo + "]");
    }

    public void setCor(String cor) { this.cor = cor; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }
}

