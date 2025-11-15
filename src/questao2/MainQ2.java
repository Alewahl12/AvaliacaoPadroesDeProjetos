package questao2;

//Teste
public class MainQ2 {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorLegado(legado);

        // O cliente usa a interface limpa, sem saber do HashMap ou códigos de moeda
        boolean resultado = processador.autorizar("1234-5678", 500.00, "BRL");
        System.out.println("Transação autorizada? " + resultado);
    }
}
