//Interface do Sujeito (Tópico de Notícias)
public interface Sujeito {
    void adicionarObservador(Observador o);
    void removerObservador(Observador o);
    void notificarObservadores(String noticia);
}

