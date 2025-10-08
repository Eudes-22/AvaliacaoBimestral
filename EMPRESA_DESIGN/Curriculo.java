//Implementações concretas de modelos
public class Curriculo implements Documento {
    private String cor;
    private String fonte;
    private String logotipo;

    public Curriculo(String cor, String fonte, String logotipo) {
        this.cor = cor;
        this.fonte = fonte;
        this.logotipo = logotipo;
    }

    @Override
    public Documento clonar() {
        return new Curriculo(this.cor, this.fonte, this.logotipo);
    }

    @Override
    public void exibir() {
        System.out.println("Currículo [Cor: " + cor + ", Fonte: " + fonte + ", Logotipo: " + logotipo + "]");
    }

    // Setters para personalização
    public void setCor(String cor) { this.cor = cor; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }
}

