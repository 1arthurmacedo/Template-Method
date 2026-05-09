public class ProcessadorVendas extends ProcessadorArquivo {
    @Override
    public void validarEstrutura() {
        System.out.println("Dados validados: data da venda, produto vendido, quantidade em estoque e valor total.");
    }

    @Override
    public void lerDados() {
        System.out.println("Dados lidos: data da venda, produto vendido, quantidade em estoque e valor total.");
    }

    @Override
    public void processarDados() {
        System.out.println("Dados processados: data da venda, produto vendido, quantidade em estoque e valor total.");
    }
}
