package questao3;

//Contexto (Context)
class UsinaNuclear {
    private EstadoUsina estadoAtual;
    // Dados dos sensores
    public double temperatura;
    public double pressao;
    public boolean sistemaResfriamentoOk = true;
    public int tempoEmAltaTemperatura = 0; // segundos

    public UsinaNuclear() {
        this.estadoAtual = new EstadoDesligada(this); // Estado inicial
    }

    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("--- Transição: " + estadoAtual.getNome() + " -> " + novoEstado.getNome() + " ---");
        this.estadoAtual = novoEstado;
    }

    // Delega a verificação para o estado atual
    public void monitorar() {
        estadoAtual.verificarCondicoes();
    }

    // Modo manutenção (Sobrescrita forçada)
    public void ativarModoManutencao() {
        if (!(estadoAtual instanceof EstadoEmergencia)) { // Segurança básica
            setEstado(new EstadoManutencao(this));
        } else {
            System.out.println("ERRO: Não é possível entrar em manutenção durante EMERGÊNCIA.");
        }
    }
}