package so;

public class GerenciadorProcessos {

    private Hardware hardware;

    public GerenciadorProcessos(Hardware hardware) {
        this.hardware = hardware;
    }

    public void executar(String nome) {
        System.out.println("[Gerenciador de Processos] Executando: " + nome);
        hardware.getCPU().processar("Processo " + nome);
    }
}