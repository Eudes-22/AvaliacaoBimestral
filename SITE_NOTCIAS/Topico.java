//Implementação do Tópico
import java.util.ArrayList;
import java.util.List;

public class Topico implements Sujeito {
    private String nome;
    private List<Observador> observadores = new ArrayList<>();

    public Topico(String nome) {
        this.nome = nome;
    }

    @Override
    public void adicionarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores(String noticia) {
        for (Observador o : observadores) {
            o.atualizar(nome, noticia);
        }
    }

    // Método específico para publicar notícia
    public void publicarNoticia(String noticia) {
        System.out.println("\n>>> Nova notícia publicada em " + nome + ": " + noticia);
        notificarObservadores(noticia);
    }
}

