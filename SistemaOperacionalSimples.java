package so;

public class SistemaOperacionalSimples {

    public static void main(String[] args) {

        Hardware hardware = new Hardware();
        Kernel kernel = new Kernel(hardware);
        API api = new API(kernel);
        AplicacaoUsuario app = new AplicacaoUsuario(api);

        app.iniciar();
    }
}