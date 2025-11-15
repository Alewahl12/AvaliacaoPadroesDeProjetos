package questao1;

// Cliente / Contexto de Execução
class ProcessadorRisco {
    private EstrategiaRisco estrategia;

    // Injeção de dependência via Setter (runtime switching)
    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void executarAnalise(ContextoFinanceiro contexto) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de risco não definida!");
        }
        System.out.println(estrategia.calcularRisco(contexto));
    }
}