package so;

public class AplicacaoUsuario {

    private API api;

    public AplicacaoUsuario(API api) {
        this.api = api;
    }

    public void iniciar() {
        System.out.println("=== Aplicação do Usuário ===");
        api.rodarPrograma("EditorDeTexto");
        api.criarArquivo("documento.txt");
    }
}