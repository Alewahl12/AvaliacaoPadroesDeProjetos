package questao1;

class ExpectedShortfallStrategy implements EstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro ctx) {
        return String.format("[Expected Shortfall] Perda média em cenários extremos: $%.2f no horizonte de %d dias",
                ctx.valorCarteira * 0.15, ctx.horizonteTempoDias);
    }
}
