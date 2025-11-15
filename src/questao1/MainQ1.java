package questao1;

//Teste
public class MainQ1 {
    public static void main(String[] args) {
        ProcessadorRisco processador = new ProcessadorRisco();
        ContextoFinanceiro dados = new ContextoFinanceiro(100000, 0.02, 10);

        // 1. Usando VaR
        processador.setEstrategia(new ValueAtRiskStrategy());
        processador.executarAnalise(dados);

        // 2. Trocando dinamicamente para Stress Test
        processador.setEstrategia(new StressTestingStrategy());
        processador.executarAnalise(dados);
    }
}
