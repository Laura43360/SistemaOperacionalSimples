package so;

public class GerenciadorMemoria {

    private Hardware hardware;

    public GerenciadorMemoria(Hardware hardware) {
        this.hardware = hardware;
    }

    public void usarMemoria(int mb) {
        System.out.println("[Gerenciador de Memória]");
        hardware.getRAM().alocar(mb);
    }
}