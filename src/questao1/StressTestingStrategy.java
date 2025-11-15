package questao1;

class StressTestingStrategy implements EstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro ctx) {
        return "[Stress Test] Simulação de Crise de 2008: Carteira resiste com queda de 30%.";
    }
}
