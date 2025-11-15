package questao2;
import java.util.HashMap;
import java.util.Map;
//Adapter
class AdaptadorLegado implements ProcessadorTransacoes {
    private SistemaBancarioLegado sistemaLegado;

    public AdaptadorLegado(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public boolean autorizar(String cartao, double valor, String moeda) {
        // 1. Adaptação de Entrada (Moderno -> Legado)
        HashMap<String, Object> paramsLegado = new HashMap<>();

        paramsLegado.put("CARD_NUMBER", cartao);
        paramsLegado.put("AMOUNT", valor);

        // Conversão de Moeda (Restrição específica)
        int codigoMoeda = switch (moeda) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> throw new IllegalArgumentException("Moeda não suportada pelo legado");
        };
        paramsLegado.put("CURRENCY_CODE", codigoMoeda);

        // Tratamento de campo obrigatório inexistente na interface moderna
        paramsLegado.put("ORIGIN_SYSTEM", "API_V2_JAVA"); // Valor padrão injetado

        // 2. Chamada ao Legado
        Map<String, Object> respostaLegado = sistemaLegado.processarTransacao(paramsLegado);

        // 3. Adaptação de Saída (Legado -> Moderno)
        // O sistema moderno espera um boolean, o legado retorna um Map com códigos
        if (respostaLegado.containsKey("CODIGO_RETORNO")) {
            int codigo = (int) respostaLegado.get("CODIGO_RETORNO");
            return codigo == 200;
        }
        return false;
    }
}