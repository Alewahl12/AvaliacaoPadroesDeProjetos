package questao1;

//Estratégias Concretas
class ValueAtRiskStrategy implements EstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro ctx) {
        // Lógica dummy
        return String.format("[VaR] Risco estimado de perda máxima: $%.2f (Baseado em volatilidade %.2f%%)",
                ctx.valorCarteira * ctx.volatilidadeMercado * 0.05, ctx.volatilidadeMercado * 100);
    }
}