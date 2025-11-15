package questao3;

//Estados Concretos

class EstadoDesligada extends EstadoUsina {
    public EstadoDesligada(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        if (usina.temperatura > 0 && usina.pressao > 0) {
            usina.setEstado(new EstadoOperacaoNormal(usina));
        }
    }
    @Override String getNome() { return "DESLIGADA"; }
}

class EstadoOperacaoNormal extends EstadoUsina {
    public EstadoOperacaoNormal(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        // Regra: Normal -> Amarelo se Temp > 300
        if (usina.temperatura > 300) {
            usina.setEstado(new EstadoAlertaAmarelo(usina));
        }
    }
    @Override String getNome() { return "OPERAÇÃO NORMAL"; }
}

class EstadoAlertaAmarelo extends EstadoUsina {
    public EstadoAlertaAmarelo(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        // Regra: Amarelo -> Vermelho se Temp > 400 por 30s
        if (usina.temperatura > 400 && usina.tempoEmAltaTemperatura > 30) {
            usina.setEstado(new EstadoAlertaVermelho(usina));
        } else if (usina.temperatura <= 300) {
            usina.setEstado(new EstadoOperacaoNormal(usina)); // Volta ao normal (bidirecional)
        }
    }
    @Override String getNome() { return "ALERTA AMARELO"; }
}

class EstadoAlertaVermelho extends EstadoUsina {
    public EstadoAlertaVermelho(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        // Regra: Vermelho -> Emergencia APENAS se resfriamento falhar
        if (!usina.sistemaResfriamentoOk) {
            usina.setEstado(new EstadoEmergencia(usina));
        } else if (usina.temperatura <= 400) {
            usina.setEstado(new EstadoAlertaAmarelo(usina)); // Pode voltar
        }
    }
    @Override String getNome() { return "ALERTA VERMELHO"; }
}

class EstadoEmergencia extends EstadoUsina {
    public EstadoEmergencia(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        System.out.println("!!! EVACUAR USINA !!!");
        // De emergência, talvez só possa ir para desligada manualmente (hard reset)
    }
    @Override String getNome() { return "EMERGÊNCIA"; }
}

class EstadoManutencao extends EstadoUsina {
    public EstadoManutencao(UsinaNuclear u) { super(u); }
    @Override
    void verificarCondicoes() {
        System.out.println("Sistema em manutenção. Sensores ignorados.");
        // Lógica para sair da manutenção seria manual
    }
    @Override String getNome() { return "MANUTENÇÃO"; }
}
