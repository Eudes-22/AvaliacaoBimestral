//Implementação concreta do Observador
public class Leitor implements Observador {
    private String nome;

    public Leitor(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String topico, String noticia) {
        System.out.println(nome + " recebeu notícia de " + topico + ": " + noticia);
    }
}

