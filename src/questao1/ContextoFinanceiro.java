package questao1;

import java.util.HashMap;
import java.util.Map;

// Contexto de Dados (Objeto de Contexto Complexo)
// Permite passar multiplos parâmetros sem poluir a assinatura do metodp
class ContextoFinanceiro {
    public double valorCarteira;
    public double volatilidadeMercado;
    public int horizonteTempoDias;
    public Map<String, Double> ativos = new HashMap<>();

    public ContextoFinanceiro(double valor, double vol, int dias) {
        this.valorCarteira = valor;
        this.volatilidadeMercado = vol;
        this.horizonteTempoDias = dias;
    }
}