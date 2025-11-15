package questao2;

// Interface Alvo (Target)
// A interface que a aplicação moderna espera usar.
interface ProcessadorTransacoes {
    // Retorna true se sucesso, false se falha
    boolean autorizar(String cartao, double valor, String moeda);
}
