public class ProcessadorClientes extends ProcessadorArquivo {
    @Override
    public void validarEstrutura() {
        System.out.println("Dados validados: nome, CPF, e-mail e telefone.");
    }

    @Override
    public void lerDados() {
        System.out.println("Dados lidos: nome, CPF, e-mail e telefone.");
    }

    @Override
    public void processarDados() {
        System.out.println("Dados processados: nome, CPF, e-mail e telefone.");
    }
}
