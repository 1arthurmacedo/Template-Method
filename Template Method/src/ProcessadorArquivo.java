public abstract class ProcessadorArquivo {
    public void abrirArquivo() {
        System.out.println("Arquivo aberto.");
    };
    public abstract void validarEstrutura();
    public abstract void lerDados();
    public abstract void processarDados();
    public void fecharArquivo() {
        System.out.println("Arquivo fechado.");
    };
    public void salvarArquivo() {
        System.out.println("Arquivo salvo.");
    };
    public void templateMethod() {
        abrirArquivo();
        validarEstrutura();
        lerDados();
        processarDados();
        fecharArquivo();
        salvarArquivo();
    };

}
