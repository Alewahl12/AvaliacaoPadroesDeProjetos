package questao4;

//Teste
public class MainQ4 {
    public static void main(String[] args) {
        // Montagem da Cadeia
        ValidadorNFe cadeia = new ValidadorSchema();
        cadeia.setProximo(new ValidadorCertificado())
                .setProximo(new ValidadorRegrasFiscais())
                .setProximo(new ValidadorBancoDados()) // Insere no DB
                .setProximo(new ValidadorSefaz());     // Vai falhar

        NfeDocumento nfe = new NfeDocumento();
        ContextoValidacao ctx = new ContextoValidacao();

        try {
            System.out.println("--- Iniciando Validação ---");
            cadeia.validar(nfe, ctx);
        } catch (Exception e) {
            System.out.println("--- Processo Interrompido: " + e.getMessage() + " ---");
        }
    }
}
