package questao3;

// Teste
public class MainQ3 {
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

        // Ciclo Normal
        usina.temperatura = 100;
        usina.pressao = 50;
        usina.monitorar(); // Liga -> Normal

        // Aumento de temperatura
        usina.temperatura = 350;
        usina.monitorar(); // Normal -> Amarelo

        // Situação Crítica
        usina.temperatura = 450;
        usina.tempoEmAltaTemperatura = 40;
        usina.monitorar(); // Amarelo -> Vermelho

        // Falha catastrófica
        usina.sistemaResfriamentoOk = false;
        usina.monitorar(); // Vermelho -> Emergencia
    }
}