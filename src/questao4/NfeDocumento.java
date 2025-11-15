package questao4;

//Documento e Contexto
class NfeDocumento {
    public String id;
    public boolean possuiSchemaValido = true;
}

class ContextoValidacao {
    public int falhasAcumuladas = 0;
    public boolean abortarCadeia = false;
}