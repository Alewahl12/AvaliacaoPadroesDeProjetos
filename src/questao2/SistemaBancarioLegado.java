package questao2;
import java.util.HashMap;
import java.util.Map;

//Sistema Legado (Adaptee)
// Classe que não podemos alterar facilmente.
class SistemaBancarioLegado {
    public Map<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println(">> LEGADO: Processando...");

        // Simula validação de moeda codificada
        Integer moedaCode = (Integer) parametros.get("CURRENCY_CODE");
        if (moedaCode == null) return Map.of("STATUS", "ERROR", "MSG", "Moeda invalida");

        // Simula processamento
        System.out.println(">> LEGADO: Recebido Moeda ID: " + moedaCode);

        // Retorno legado também é um mapa complexo
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("CODIGO_RETORNO", 200);
        resposta.put("MENSAGEM", "SUCESSO_OPERACAO");
        return resposta;
    }
}