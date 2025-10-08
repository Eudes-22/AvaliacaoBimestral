public class Main {
    public static void main(String[] args) {
        // Criando modelos base
        Curriculo modeloCurriculo = new Curriculo("Azul", "Arial", "LogoEmpresa");
        PropostaComercial modeloProposta = new PropostaComercial("Cinza", "Times New Roman", "LogoCorp");
        Relatorio modeloRelatorio = new Relatorio("Preto", "Calibri", "LogoGlobal");

        // Clonando e personalizando
        Curriculo curriculoCliente = (Curriculo) modeloCurriculo.clonar();
        curriculoCliente.setCor("Verde");
        curriculoCliente.setFonte("Verdana");
        curriculoCliente.setLogotipo("LogoClienteA");

        PropostaComercial propostaCliente = (PropostaComercial) modeloProposta.clonar();
        propostaCliente.setCor("Vermelho");
        propostaCliente.setLogotipo("LogoClienteB");

        Relatorio relatorioCliente = (Relatorio) modeloRelatorio.clonar();
        relatorioCliente.setFonte("Courier New");

        // Exibindo documentos
        System.out.println("=== Modelos Originais ===");
        modeloCurriculo.exibir();
        modeloProposta.exibir();
        modeloRelatorio.exibir();

        System.out.println("\n=== Documentos Personalizados ===");
        curriculoCliente.exibir();
        propostaCliente.exibir();
        relatorioCliente.exibir();
    }
}

