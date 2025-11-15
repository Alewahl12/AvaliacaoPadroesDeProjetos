package questao3;

// Interface do Estado (State)
abstract class EstadoUsina {
    protected UsinaNuclear usina;

    public EstadoUsina(UsinaNuclear usina) {
        this.usina = usina;
    }

    abstract void verificarCondicoes();
    abstract String getNome();
}
