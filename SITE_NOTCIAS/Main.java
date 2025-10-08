public class Main {
    public static void main(String[] args) {
        // Criar tópicos
        Topico politica = new Topico("Política");
        Topico esportes = new Topico("Esportes");
        Topico tecnologia = new Topico("Tecnologia");

        // Criar leitores
        Leitor leitor1 = new Leitor("Alice");
        Leitor leitor2 = new Leitor("Bruno");
        Leitor leitor3 = new Leitor("Carla");

        // Inscrições
        politica.adicionarObservador(leitor1);
        politica.adicionarObservador(leitor2);

        esportes.adicionarObservador(leitor2);
        esportes.adicionarObservador(leitor3);

        tecnologia.adicionarObservador(leitor1);
        tecnologia.adicionarObservador(leitor3);

        // Publicar notícias
        politica.publicarNoticia("Novo projeto de lei aprovado.");
        esportes.publicarNoticia("Time X vence campeonato.");
        tecnologia.publicarNoticia("Novo smartphone lançado.");
    }
}

