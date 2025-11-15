package questao1;


//Interface da Estratégia (Abstração)
// Define o contrato comum. Segue o DIP (Dependency Inversion Principle),
// pois o processador dependerá desta abstração, não de classes concretas
interface EstrategiaRisco {
    String calcularRisco(ContextoFinanceiro contexto);
}