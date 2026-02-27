package so;

public class GerenciadorArquivos {

    private Hardware hardware;

    public GerenciadorArquivos(Hardware hardware) {
        this.hardware = hardware;
    }

    public void salvar(String nome) {
        System.out.println("[Gerenciador de Arquivos]");
        hardware.getHD().gravar(nome);
    }
}