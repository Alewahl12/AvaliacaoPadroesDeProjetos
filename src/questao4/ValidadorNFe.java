package questao4;

// Handler Abstrato (Chain)
abstract class ValidadorNFe {
    protected ValidadorNFe proximo;
    protected long timeoutMs = 1000; // Constraint de timeout

    public ValidadorNFe setProximo(ValidadorNFe proximo) {
        this.proximo = proximo;
        return proximo; // Interface fluente para construção
    }

    public void validar(NfeDocumento nfe, ContextoValidacao ctx) throws Exception {
        // 1. Circuit Breaker
        if (ctx.falhasAcumuladas >= 3 || ctx.abortarCadeia) {
            System.out.println("[" + this.getClass().getSimpleName() + "] Circuit Breaker ativado. Pulando.");
            return;
        }

        // 2. Execução Lógica Local com Timeout Simulado
        long inicio = System.currentTimeMillis();
        boolean sucesso = executarValidacao(nfe);
        long fim = System.currentTimeMillis();

        if ((fim - inicio) > timeoutMs) {
            throw new Exception("Timeout no validador " + this.getClass().getSimpleName());
        }

        if (!sucesso) {
            ctx.falhasAcumuladas++;
            System.out.println("[" + this.getClass().getSimpleName() + "] Falhou.");
            // Lógica condicional: Se falhar, pode lançar exceção para rollback ou continuar
            // Aqui assumimos que falha crítica lança exceção para rollback
            throw new Exception("Erro de validação em " + this.getClass().getSimpleName());
        } else {
            System.out.println("[" + this.getClass().getSimpleName() + "] Sucesso.");
        }

        // 3. Passa para o próximo (Recursão para permitir Rollback na volta)
        if (proximo != null) {
            try {
                proximo.validar(nfe, ctx);
            } catch (Exception e) {
                // 4. Rollback na volta da pilha
                this.rollback(nfe);
                throw e; // Repassa o erro para cima
            }
        }
    }

    protected abstract boolean executarValidacao(NfeDocumento nfe);

    // Hook para rollback (padrão não faz nada)
    protected void rollback(NfeDocumento nfe) { }
}
