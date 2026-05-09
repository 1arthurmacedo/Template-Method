public class Main {
    public static void main(String[] args) {
        ProcessadorArquivo processoCliente = new ProcessadorClientes();
        processoCliente.templateMethod();
        System.out.println("/////////");
        ProcessadorArquivo processoProdutos = new ProcessadorProdutos();
        processoProdutos.templateMethod();
        System.out.println("/////////");
        ProcessadorArquivo processoVendas = new ProcessadorVendas();
        processoVendas.templateMethod();
    }
}