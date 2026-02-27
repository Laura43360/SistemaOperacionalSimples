package so;

public class Hardware {

    private CPU cpu;
    private RAM ram;
    private HD hd;

    public Hardware() {
        cpu = new CPU();
        ram = new RAM();
        hd = new HD();
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public HD getHD() {
        return hd;
    }
}