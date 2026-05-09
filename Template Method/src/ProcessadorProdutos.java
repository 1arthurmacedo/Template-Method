public class ProcessadorProdutos extends ProcessadorArquivo {
    @Override
    public void validarEstrutura() {
        System.out.println("Dados validados: código, descrição, preço e quantidade em estoque.");
    }

    @Override
    public void lerDados() {
        System.out.println("Dados lidos: código, descrição, preço e quantidade em estoque.");
    }

    @Override
    public void processarDados() {
        System.out.println("Dados processados: código, descrição, preço e quantidade em estoque.");
    }
}
